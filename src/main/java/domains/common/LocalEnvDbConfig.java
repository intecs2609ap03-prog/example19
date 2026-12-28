package domains.common;

public class LocalEnvDbConfig implements IDbConfig {
	private static LocalEnvDbConfig s_instance = null;
	private static final Object S_LOCK = new Object();
	
	private LocalEnvDbConfig() {}
	
	public static IDbConfig getInstance() {
		synchronized(S_LOCK) {
			if (s_instance == null)
				s_instance = new LocalEnvDbConfig();
		}
		
		return s_instance;
	}
	
	public String getUrl() {
		return "jdbc:mysql://localhost:3306/sample_java_web";
	}
	
	public String getUser() {
		return "root";
	}
	
	public String getPassword() {
		return "pass";
	}
}
