/*
 * Copyright (c) 2021 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.lang.reflect.Method;

import com.sun.codemodel.JExpression;
import com.sun.codemodel.JOp;

public class JOpUtil {

	private JOpUtil(){
	}

	@SuppressWarnings("deprecation")
	static
	public boolean hasTopOp(JExpression expression){

		try {
			Method hasTopOpMethod = JOp.class.getDeclaredMethod("hasTopOp", JExpression.class);
			if(!hasTopOpMethod.isAccessible()){
				hasTopOpMethod.setAccessible(true);
			}

			return (Boolean)hasTopOpMethod.invoke(null, expression);
		} catch(ReflectiveOperationException roe){
			throw new RuntimeException(roe);
		}
	}
}