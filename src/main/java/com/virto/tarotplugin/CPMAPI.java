package com.virto.tarotplugin;

import com.tom.cpm.api.ICPMPlugin;
import com.tom.cpm.api.IClientAPI;
import com.tom.cpm.api.ICommonAPI;

public class CPMAPI implements ICPMPlugin {
	// Remova: public static CPMExperiencePlugin instance;
	private static boolean apiReady;
	private static IClientAPI cpmApi;
	private static ICommonAPI cpmCApi;

	// Torne o construtor público
	public CPMAPI() {
	}

	@Override
	public void initClient(IClientAPI api) {
		cpmApi = api;
		apiReady = true;
	}

	@Override
	public void initCommon(ICommonAPI api) {
		cpmCApi = api;
	}

	@Override
	public String getOwnerModId() {
		return "automotioncpmplugin";
	}

	public static IClientAPI getCpmApi() {
		return cpmApi;
	}
	public static ICommonAPI getCpmCApi() {
		return cpmCApi;
	}

	public static boolean isApiReady() {
		return apiReady;
	}
}