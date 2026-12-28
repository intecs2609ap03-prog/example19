package domains.dictionary;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import domains.common.IDbConfig;

public class DictionaryDao {
	private static DictionaryDao s_instance = null;
	private static final Object S_LOCK = new Object();
	private IDbConfig _dbConfig;
	
	private DictionaryDao(IDbConfig dbConfig) {
		_dbConfig = dbConfig;
	}
	
	public static DictionaryDao getInstance(IDbConfig dbConfig) {
		synchronized(S_LOCK) {
			if (s_instance == null)
				s_instance = new DictionaryDao(dbConfig);
		}
		
		return s_instance;
	}
	
	public Connection getConnection() throws SQLException {
		var url = _dbConfig.getUrl();
		var user = _dbConfig.getUser();
		var password = _dbConfig.getPassword();
		return DriverManager.getConnection(url, user, password);
	}
	
	private boolean isExistsEnWord(Connection conn, String word) throws SQLException  {
		var query = "SELECT COUNT(*) FROM dictionary WHERE engword = ?";
		
		var resultQuery = 0;
		try(var stmt = conn.prepareStatement(query)) {
			stmt.setString(1, word);
			try (var resultSet = stmt.executeQuery()) {
				resultSet.next();
				resultQuery = resultSet.getInt(1);
			}
		}
		
		var result = resultQuery > 0;
		return result;
	}
	
	private boolean isExistsJpWord(Connection conn, String word) throws SQLException  {
		var query = "SELECT COUNT(*) FROM dictionary WHERE jpword = ?";
		
		var resultQuery = 0;
		try(var stmt = conn.prepareStatement(query)) {
			stmt.setString(1, word);
			try (var resultSet = stmt.executeQuery()) {
				resultSet.next();
				resultQuery = resultSet.getInt(1);
			}
		}
		
		var result = resultQuery > 0;
		return result;
	}
	
	public DictionaryList read(Connection conn) throws SQLException {
		var query = "SELECT * FROM dictionary";
		
		var result = new DictionaryList();
		try(var stmt = conn.createStatement();
			var resultSet = stmt.executeQuery(query)) {
			var tmp = (Dictionary)null;
			while(resultSet.next()) {
				tmp = new Dictionary(
					resultSet.getString("engword"),
					resultSet.getString("jpword")
				);
				result.add(tmp);
			}
		}
		
		return result;
	}
	
	public void create(Connection conn, String en, String jp) throws SQLException  {
		var isEnExists = this.isExistsEnWord(conn, en);
		var isJpExists = this.isExistsJpWord(conn, jp);
		
		var errorType = isEnExists && isJpExists ? DictionaryCantCreateException.ErrorType.EnglishAndJapaneseExisted : 
						isEnExists ? DictionaryCantCreateException.ErrorType.EnglishExisted : 
						isJpExists ? DictionaryCantCreateException.ErrorType.JapaenseExisted : 
									 null;
		
		if (isEnExists || isJpExists) 
			throw new DictionaryCantCreateException(en, jp, errorType);
		
		var query = "INSERT INTO dictionary(engword, jpword) VALUES(?, ?);";
		
		try(var stmt = conn.prepareStatement(query)) {
			stmt.setString(1, en);
			stmt.setString(2, jp);
			stmt.execute();
		}
	}
	
	public String FindJapaneseByEnglish(Connection conn, String en) throws SQLException {
		var isEnExists = this.isExistsEnWord(conn, en);
		if (!isEnExists) throw new DictionaryJapaneseNotFoundByEnglishException(en);
		
		var query = "SELECT jpword FROM dictionary WHERE engword = ?";
		
		var result = "";
		try(var stmt = conn.prepareStatement(query)) {
			stmt.setString(1, en);
			try (var resultSet = stmt.executeQuery()) {
				resultSet.next();
				result = resultSet.getString("jpword");
			}
		}
		
		return result;
	}
	
	public DictionaryList FindJapaneseWordsByEnglish(Connection conn, String en) throws SQLException {
		var query = "SELECT jpword, engword FROM dictionary WHERE engword LIKE ?";
		
		var result = new DictionaryList();
		try(var stmt = conn.prepareStatement(query)) {
			stmt.setString(1, en + "%");
			try (var resultSet = stmt.executeQuery()) {
				var jpwordTmp = "";
				var engwordTmp = "";
				var dictionaryTmp = (Dictionary)null;
				while(resultSet.next() ) {
					jpwordTmp = resultSet.getString("jpword");
					engwordTmp = resultSet.getString("engword");
					dictionaryTmp = new Dictionary(engwordTmp, jpwordTmp);
					result.add(dictionaryTmp);
				}
			}
		}
		
		return result;
	}
	
	public void Update(Connection conn, String en, String jp) throws SQLException {
		var isEnExists = this.isExistsEnWord(conn, en);
		if (!isEnExists) throw new DictionaryJapaneseNotFoundByEnglishException(en);
		
		var query = "UPDATE dictionary SET jpword = ? Where engword = ?";
		
		try(var stmt = conn.prepareStatement(query)) {
			stmt.setString(1, jp);
			stmt.setString(2, en);
			stmt.execute();
		}
	}
}