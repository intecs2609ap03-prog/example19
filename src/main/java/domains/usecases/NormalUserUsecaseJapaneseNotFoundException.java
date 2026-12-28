package domains.usecases;

public class NormalUserUsecaseJapaneseNotFoundException extends RuntimeException {
	private String _en;
	
	public NormalUserUsecaseJapaneseNotFoundException(String en) {
		_en = en;
	}
	
	public String getEnglish() {
		return _en;
	}
	
	@Override
	public String getMessage() {
		return "英単語" + _en + "は未登録です。";
	}
	
	@Override
	public String toString() {
		return "NormalUserUsecaseJapaneseNotFoundException" + this.getMessage();
	}
}
