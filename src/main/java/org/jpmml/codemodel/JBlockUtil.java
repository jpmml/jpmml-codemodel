/*
 * Copyright (c) 2021 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

import com.sun.codemodel.JBlock;
import com.sun.codemodel.JFormatter;
import com.sun.codemodel.JStatement;

public class JBlockUtil {

	private JBlockUtil(){
	}

	@SuppressWarnings("deprecation")
	static
	public void clear(JBlock block){
		List<?> content;

		try {
			Field contentField = JBlock.class.getDeclaredField("content");
			if(!contentField.isAccessible()){
				contentField.setAccessible(true);
			}

			content = (List<?>)contentField.get(block);
		} catch(ReflectiveOperationException roe){
			throw new RuntimeException(roe);
		}

		content.clear();

		block.pos(content.size());
	}

	@SuppressWarnings("deprecation")
	static
	public <T> T insert(JBlock block, T object){

		try {
			Method insertMethod = JBlock.class.getDeclaredMethod("insert", Object.class);
			if(!insertMethod.isAccessible()){
				insertMethod.setAccessible(true);
			}

			insertMethod.invoke(block, object);
		} catch(ReflectiveOperationException roe){
			throw new RuntimeException(roe);
		}

		return object;
	}

	static
	public void insertAll(JBlock block, List<?> objects){

		for(Object object : objects){

			if(object instanceof JStatement){
				JStatement statement = (JStatement)object;

				block.add(statement);
			} else

			{
				JBlockUtil.insert(block, object);
			}
		}

	}

	@SuppressWarnings("deprecation")
	static
	public void generateBody(JBlock block, JFormatter formatter){

		try {
			Method generateBodyMethod = JBlock.class.getDeclaredMethod("generateBody", JFormatter.class);
			if(!generateBodyMethod.isAccessible()){
				generateBodyMethod.setAccessible(true);
			}

			generateBodyMethod.invoke(block, formatter);
		} catch(ReflectiveOperationException roe){
			throw new RuntimeException(roe);
		}
	}
}