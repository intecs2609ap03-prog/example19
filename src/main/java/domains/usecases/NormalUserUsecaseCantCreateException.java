package domains.usecases;

public class NormalUserUsecaseCantCreateException extends RuntimeException {
	public enum ErrorType {
		EnglishExisted,
		JapaenseExisted,
		EnglishAndJapaneseExisted
	}
	
	private String _en;
	private String _jp;
	private ErrorType _type;
	
	public NormalUserUsecaseCantCreateException(String en, String jp, ErrorType type) {
		_en = en;
		_jp = jp;
		_type = type;
	}
	
	@Override
	public String getMessage() {
		var cause = _type == ErrorType.EnglishExisted ? "英語がすでに登録済みです。" :
			_type == ErrorType.JapaenseExisted ? "日本語がすでに登録済みです。" :
			_type == ErrorType.EnglishAndJapaneseExisted ? "英語と日本語両方が登録済みです。" : null;
		
		return  " 英単語:" + _en + 
				" 日本語:" + _jp + 
				" を保存できませんでした。"
				+ "原因: " + cause ;
	}
	
	@Override
	public String toString() {
		return "NormalUserUsecaseCantCreateException : " + this.getMessage();
	}
	
	public String getEn() {
		return _en;
	}
	
	public String getJp() {
		return _jp;
	}
	
	public ErrorType getErrorType() {
		return _type;
	}
}
