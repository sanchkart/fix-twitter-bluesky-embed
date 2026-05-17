package org.sanchir.fixlink.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LinkFixerServiceTest {

    private val service = LinkFixerService()

    @Test
    fun `should fix twitter links`() {
        val original = "https://twitter.com/jack/status/20"
        val expected = "https://fxtwitter.com/jack/status/20"
        assertEquals(expected, service.fixLink(original))
    }

    @Test
    fun `should fix x links`() {
        val original = "https://x.com/elonmusk/status/123456789"
        val expected = "https://fixupx.com/elonmusk/status/123456789"
        assertEquals(expected, service.fixLink(original))
    }

    @Test
    fun `should fix bluesky links`() {
        val original = "https://bsky.app/profile/did:plc:z72gvieosvcyfmi6vaxm662r/post/3k6xx77v7oc2c"
        val expected = "https://fxbsky.app/profile/did:plc:z72gvieosvcyfmi6vaxm662r/post/3k6xx77v7oc2c"
        assertEquals(expected, service.fixLink(original))
    }

    @Test
    fun `should not change other links`() {
        val original = "https://google.com"
        assertEquals(original, service.fixLink(original))
    }
}
