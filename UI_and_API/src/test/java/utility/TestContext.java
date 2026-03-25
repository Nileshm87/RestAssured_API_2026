package utility;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

	private Map<String, String> data = new HashMap<>();

	public void setValue(String key, String value)
	{
		data.put(key, value);
	}

	public String getValue(String key) 
	{
		return data.get(key);
	}
}
