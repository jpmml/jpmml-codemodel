/*
 * Copyright (c) 2022 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

import com.sun.codemodel.JDefinedClass;
import com.sun.codemodel.JMethod;

public class JCodeModelUtil {

	private JCodeModelUtil(){
	}

	static
	public JDefinedClass getNestedClass(JDefinedClass clazz, String name){

		for(Iterator<JDefinedClass> it = clazz.classes(); it.hasNext(); ){
			JDefinedClass nestedClazz = it.next();

			if(Objects.equals(name, nestedClazz.name())){
				return nestedClazz;
			}
		}

		return null;
	}

	static
	public JMethod getMethod(JDefinedClass clazz, String name){
		Collection<JMethod> methods = clazz.methods();

		for(JMethod method : methods){

			if(Objects.equals(name, method.name())){
				return method;
			}
		}

		return null;
	}
}