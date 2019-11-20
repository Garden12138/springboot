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

package com.garden.core.activiti.exception;

import lombok.Data;

/**
 * Activiti自定义异常
 * Created by Garden on 2019/11/15.
 */
@Data
public class ActivitiException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
    private String message;
    private int status = 500;
    
    public ActivitiException(String message) {
		super(message);
		this.message = message;
	}
	
	public ActivitiException(String message, Throwable e) {
		super(message, e);
		this.message = message;
	}
	
	public ActivitiException(String message, int status) {
		super(message);
		this.message = message;
		this.status = status;
	}
	
	public ActivitiException(String message, int status, Throwable e) {
		super(message, e);
		this.message = message;
		this.status = status;
	}
	
	
}
