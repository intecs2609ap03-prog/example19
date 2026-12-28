package domains.dictionary;

public class DictionaryJapaneseNotFoundByEnglishException extends RuntimeException {
	private String _en;
	
	public DictionaryJapaneseNotFoundByEnglishException(String en) {
		_en = en;
	}
	
	@Override
	public String getMessage() {
		return "DB内に英単語" + _en + "に対応する日本語が発見できませんでした。";
	}
	
	@Override
	public String toString() {
		return "DictionaryJapaneseNotFoundByEnglishException : " + this.getMessage();
	}
	
	public String getEnglish() {
		return _en;
	}
}
	