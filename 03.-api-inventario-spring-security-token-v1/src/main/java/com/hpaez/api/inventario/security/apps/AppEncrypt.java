package com.hpaez.api.inventario.security.apps;

import com.hpaez.api.inventario.security.util.Encrypt;

public class AppEncrypt {

	public static void main(String[] args) {
		System.out.println(Encrypt.encrypt("789"));
	}

}
