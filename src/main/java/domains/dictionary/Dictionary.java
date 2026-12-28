package domains.dictionary;

public class Dictionary {
	private String _en;
	private String _jp;
	
	public Dictionary(String en, String jp) {
		_en = en;
		_jp = jp;
	}
	
	public String getEn() {
		return _en;
	}
	
	public String getJp() {
		return _jp;
	}
}
