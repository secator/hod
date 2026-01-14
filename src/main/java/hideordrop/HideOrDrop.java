/*
 * Hide Or Drop v0.0.1
 * Copyright (c) 2026. https://secator.com/hod/
 */
package hideordrop;

import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;

public class HideOrDrop implements BurpExtension {

    private static final String NAME = "Hide Or Drop";
    private static final String VERSION = "0.0.1";
    private static final String URL = "https://secator.com/hod/";
    private static MontoyaApi MontoyaApi;

    @Override
    public void initialize(MontoyaApi api) {
        MontoyaApi = api;
        api.extension().setName(NAME);

        api.userInterface().registerContextMenuItemsProvider(new HodContextMenuItemsProvider());
        api.proxy().registerRequestHandler(new HodProxyHttpRequestHandler());

        api.logging().logToOutput(NAME + " v" + VERSION + ", (c) " + URL);
    }

    public static MontoyaApi getApi() {
        return MontoyaApi;
    }
}
