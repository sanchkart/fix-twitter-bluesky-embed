package org.sanchir.fixlink.service

import org.springframework.stereotype.Service

@Service
class LinkFixerService {

    fun fixLink(url: String): String {
        return when {
            url.contains("twitter.com") -> url.replace("twitter.com", "fxtwitter.com")
            url.contains("x.com") -> url.replace("x.com", "fixupx.com")
            url.contains("bsky.app") -> url.replace("bsky.app", "fxbsky.app")
            else -> url
        }
    }
}
