/*
 * Copyright (c) 2026 Villu Ruusmann
 */
package org.jpmml.codemodel;

import java.util.ArrayList;
import java.util.List;

import com.sun.codemodel.JBlock;
import com.sun.codemodel.JCatchBlock;
import com.sun.codemodel.JClass;
import com.sun.codemodel.JExpression;
import com.sun.codemodel.JFormatter;
import com.sun.codemodel.JMod;
import com.sun.codemodel.JStatement;
import com.sun.codemodel.JTryBlock;
import com.sun.codemodel.JType;
import com.sun.codemodel.JVar;

public class JTryWithResourcesBlock implements JStatement {

	private JBlock resourceGenerator = new JBlock(false, false);

	private List<JVar> resources = new ArrayList<>();

	private JBlock body = new JBlock();

	private JTryBlock tryBlock = null;

	private List<JCatchBlock> catches = new ArrayList<>();

	private JBlock _finally = null;


	public JTryWithResourcesBlock(){
	}

	@Override
	public void state(JFormatter formatter){

		if(this.resources.isEmpty()){
			throw new IllegalStateException();
		}

		formatter.p("try (");

		for(int i = 0; i < this.resources.size(); i++){
			JVar resource = this.resources.get(i);

			if(i > 0){
				formatter.p(';');
			}

			formatter.b(resource);
		}

		formatter.p(')');

		formatter.g(this.body);

		for(JCatchBlock catchBlock : this.catches){
			formatter.g(catchBlock);
		}

		if(this._finally != null){
			formatter.p("finally").g(this._finally);
		}

		formatter.nl();
	}

	public JVar resource(JType type, String name, JExpression init){
		return resource(JMod.NONE, type, name, init);
	}

	public JVar resource(int mods, JType type, String name, JExpression init){
		JVar resource = this.resourceGenerator.decl(mods, type, name, init);

		this.resources.add(resource);

		return resource;
	}

	public JBlock body(){
		return this.body;
	}

	public JCatchBlock _catch(JClass exception){

		if(this.tryBlock == null){
			JBlock block = new JBlock();

			this.tryBlock = block._try();
		}

		JCatchBlock catchBlock = this.tryBlock._catch(exception);

		this.catches.add(catchBlock);

		return catchBlock;
	}

	public JBlock _finally(){

		if(this._finally == null){
			this._finally = new JBlock();
		}

		return this._finally;
	}
}