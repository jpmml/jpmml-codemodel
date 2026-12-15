/*
 * Copyright (c) 2021 Villu Ruusmann
 */
package org.jpmml.codemodel;

import com.sun.codemodel.JFormatter;
import com.sun.codemodel.JStatement;

public class JEmptyStatement implements JStatement {

	@Override
	public void state(JFormatter formatter){
		formatter.p(';');

		formatter.nl();
	}
}