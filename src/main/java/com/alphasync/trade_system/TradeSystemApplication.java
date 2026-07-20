package com.alphasync.trade_system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 💡 解法：改用 excludeName 並傳入「字串」，這樣上面就不需要 import 任何 jdbc 類別了！
// 💡 終極解法：把 DataSource 和 MyBatis 的自動設定都一起強制關閉！
// 最終解決方法 修改 pom.xml 裡面的 dependency -mybatis、oracle
@SpringBootApplication
@MapperScan("com.alphasync.trade_system.mapper")
public class TradeSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(TradeSystemApplication.class, args);
	}
}