/**
 * Copyright 2018 人人开源 http://www.renren.io
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */

package com.garden.core.activiti.base;

import java.util.HashMap;
import java.util.Map;

/**
 * 返回格式类
 * Created by Garden on 2019/11/18.
 */
public class R extends HashMap<String, Object> {
	private static final long serialVersionUID = 1L;
	
	public R() {
		put("status", 200);
		put("message", "success");
		put("data","");
	}
	
	public static R error() {
		return error(500, "未知异常，请联系管理员");
	}
	
	public static R error(String message) {
		return error(500, message);
	}
	
	public static R error(int status, String message) {
		R r = new R();
		r.put("status", status);
		r.put("message", message);
		return r;
	}

	public static R ok() {
		return new R();
	}

	public static R ok(Object data) {
		R r = new R();
		r.put("data", data);
		return r;
	}
	
	public static R ok(Map<String, Object> map) {
		R r = new R();
		r.putAll(map);
		return r;
	}

	@Override
	public R put(String key, Object value) {
		super.put(key, value);
		return this;
	}
}
