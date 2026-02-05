package ir.programchi.providers;

import android.content.SearchRecentSuggestionsProvider;

public class ProviderSuggestion extends SearchRecentSuggestionsProvider {
    public final static String AUTHORITY = "ir.programchi.providers.ProviderSuggestion";
    public final static int MODE = DATABASE_MODE_QUERIES;

    public ProviderSuggestion(){
        setupSuggestions(AUTHORITY, MODE);
    }

}
