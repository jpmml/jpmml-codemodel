/*
 * Copyright (c) 2021 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.util.Objects;

import com.sun.codemodel.JAssignmentTarget;
import com.sun.codemodel.JExpression;
import com.sun.codemodel.JExpressionImpl;
import com.sun.codemodel.JFormatter;
import com.sun.codemodel.JStatement;

public class JCompoundAssignment extends JExpressionImpl implements JStatement {

	private JAssignmentTarget leftHandSide = null;

	private JExpression rightHandSide = null;

	private String operator = null;


	public JCompoundAssignment(JAssignmentTarget leftHandSide, JExpression rightHandSide, String operator){
		this.leftHandSide = Objects.requireNonNull(leftHandSide);
		this.rightHandSide = Objects.requireNonNull(rightHandSide);
		this.operator = Objects.requireNonNull(operator);

		switch(operator){
			case "+=":
			case "-=":
				break;
			default:
				throw new IllegalArgumentException(operator);
		}
	}

	@Override
	public void generate(JFormatter formatter){
		formatter.g(this.leftHandSide).p(padOperator(this.operator)).g(this.rightHandSide);
	}

	@Override
	public void state(JFormatter formatter){
		formatter.g(this).p(";");

		formatter.nl();
	}

	static
	private String padOperator(String operator){

		switch(operator){
			case "-=":
				return " -=";
			default:
				return operator;
		}
	}
}