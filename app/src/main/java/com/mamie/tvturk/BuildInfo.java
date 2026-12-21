package com.mamie.tvturk;

/** Fichier de réglages modifiable à distance (page web du dépôt tv-turk-web). */
public final class BuildInfo {
    /** API GitHub : à jour en quelques secondes, et les réponses « inchangé » ne sont pas décomptées. */
    public static final String REMOTE_URL = "https://api.github.com/repos/Lturko-54/tv-turk-web/contents/config.json";
    /** Secours si l'API GitHub refuse (limite atteinte). */
    public static final String RAW_URL = "https://raw.githubusercontent.com/Lturko-54/tv-turk-web/main/config.json";
}
