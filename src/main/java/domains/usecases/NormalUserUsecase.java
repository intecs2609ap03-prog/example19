package domains.usecases;

import java.sql.SQLException;

import domains.common.IDbConfig;
import domains.dictionary.DictionaryCantCreateException;
import domains.dictionary.DictionaryDao;
import domains.dictionary.DictionaryJapaneseNotFoundByEnglishException;
import domains.dictionary.DictionaryList;

public class NormalUserUsecase {
	private static NormalUserUsecase s_instance = null;
	private static final Object S_LOCK = new Object();
	private IDbConfig _dbConfig;
	
	private NormalUserUsecase(IDbConfig dbConfig) {
		_dbConfig = dbConfig;
	}
	
	public static NormalUserUsecase getInstance(IDbConfig dbConfig) {
		synchronized(S_LOCK) {
			if (s_instance == null)
				s_instance = new NormalUserUsecase(dbConfig);
		}
		
		return s_instance;
	}
	
	// 英語から日本語を探すメソッド(完全一致)
	// ない場合JapaneseNotFoundException
	public String SearchByEnglish(String en) throws SQLException {
		var dictoinaryDao = DictionaryDao.getInstance(_dbConfig);
		var jp = "";
		try(var conn = dictoinaryDao.getConnection()) {
			jp = dictoinaryDao.FindJapaneseByEnglish(conn, en);
		}catch(DictionaryJapaneseNotFoundByEnglishException e) {
			var word = e.getEnglish();
			throw new NormalUserUsecaseJapaneseNotFoundException(word);
		}
		
		return jp;
	}
	
	// 英語から日本語をあいまい検索で探すメソッド
	public DictionaryList SearchDictionariesByEnglish(String en) throws SQLException {
		var dictoinaryDao = DictionaryDao.getInstance(_dbConfig);
		
		var result = (DictionaryList)null;
		try(var conn = dictoinaryDao.getConnection()) {
			result = dictoinaryDao.FindJapaneseWordsByEnglish(conn, en);
		}
		
		return result;
	}
	
	// 英語と日本語登録要メソッド
	public void RegisterDictionary(String en, String jp) throws SQLException {
		var dictoinaryDao = DictionaryDao.getInstance(_dbConfig);
		
		try(var conn = dictoinaryDao.getConnection()) {
			dictoinaryDao.create(conn, en, jp);
		}catch(DictionaryCantCreateException e) {
			var target_en = e.getEn();
			var target_jp = e.getJp();
			var catchedErrorType = e.getErrorType();
			var errorType = catchedErrorType == DictionaryCantCreateException.ErrorType.EnglishAndJapaneseExisted ? NormalUserUsecaseCantCreateException.ErrorType.EnglishAndJapaneseExisted :
							catchedErrorType == DictionaryCantCreateException.ErrorType.EnglishExisted ? NormalUserUsecaseCantCreateException.ErrorType.EnglishExisted :
							catchedErrorType == DictionaryCantCreateException.ErrorType.JapaenseExisted ? NormalUserUsecaseCantCreateException.ErrorType.JapaenseExisted :
							null;
			throw new NormalUserUsecaseCantCreateException(target_en, target_jp, errorType);
		}
	}
	
	public void UpdateDictionary(String en, String jp) throws SQLException {
		var dictoinaryDao = DictionaryDao.getInstance(_dbConfig);
		try(var conn = dictoinaryDao.getConnection()) {
			dictoinaryDao.Update(conn, en, jp);
		}catch(DictionaryJapaneseNotFoundByEnglishException e) {
			var word = e.getEnglish();
			throw new NormalUserUsecaseJapaneseNotFoundException(word);
		}
	}
}