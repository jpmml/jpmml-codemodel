/*
 * Copyright (c) 2021 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.lang.reflect.Field;
import java.util.List;

import com.sun.codemodel.JBlock;
import com.sun.codemodel.JCase;
import com.sun.codemodel.JSwitch;

public class JSwitchUtil {

	private JSwitchUtil(){
	}

	@SuppressWarnings("deprecation")
	static
	public void chainCases(JSwitch switchStatement, JCase firstCase, JCase secondCase){
		List<JCase> cases;

		try {
			Field casesField = JSwitch.class.getDeclaredField("cases");
			if(!casesField.isAccessible()){
				casesField.setAccessible(true);
			}

			cases = (List)casesField.get(switchStatement);
		} catch(ReflectiveOperationException roe){
			throw new RuntimeException(roe);
		}

		int index = cases.indexOf(firstCase);
		if(index < 0){
			throw new IllegalArgumentException();
		} // End if

		if(cases.contains(secondCase)){
			cases.remove(secondCase);
		}

		cases.add(index + 1, secondCase);

		try {
			Field bodyField = JCase.class.getDeclaredField("body");
			if(!bodyField.isAccessible()){
				bodyField.setAccessible(true);
			}

			JBlock body = (JBlock)bodyField.get(firstCase);

			bodyField.set(firstCase, null);
			bodyField.set(secondCase, body);
		} catch(ReflectiveOperationException roe){
			throw new RuntimeException(roe);
		}
	}
}