/*
 * Copyright (c) 2020 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.util.Objects;

import com.sun.codemodel.JExpression;
import com.sun.codemodel.JExpressionImpl;
import com.sun.codemodel.JFormatter;

public class JWrappedExpression extends JExpressionImpl {

	private JExpression expression = null;


	public JWrappedExpression(JExpression expression){
		setExpression(expression);
	}

	@Override
	public void generate(JFormatter formatter){
		JExpression expression = getExpression();

		expression.generate(formatter);
	}

	public JExpression getExpression(){
		return this.expression;
	}

	public void setExpression(JExpression expression){
		this.expression = Objects.requireNonNull(expression);
	}
}