package domains.sandbox;

import java.sql.SQLException;

import domains.common.LocalEnvDbConfig;
import domains.usecases.NormalUserUsecase;

public class PrintDebug {
	public static void main(String[] args) throws SQLException {
		var dbConfig = LocalEnvDbConfig.getInstance();
		var normalUserUsecase = NormalUserUsecase.getInstance(dbConfig);
		
		normalUserUsecase.UpdateDictionary("LightMachineGun", "ライトマシンガン");
	}
}
