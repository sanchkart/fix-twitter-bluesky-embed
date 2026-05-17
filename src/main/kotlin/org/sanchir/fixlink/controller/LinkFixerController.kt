package org.sanchir.fixlink.controller

import org.sanchir.fixlink.service.LinkFixerService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag

@RestController
@Tag(name = "Link Fixer", description = "Endpoints for fixing X/Twitter and Bluesky links")
class LinkFixerController(private val linkFixerService: LinkFixerService) {

    @GetMapping("/fix")
    @Operation(summary = "Fix a social media link", description = "Replaces twitter.com, x.com, and bsky.app with their embed-friendly counterparts")
    fun fix(@Parameter(description = "The original URL to fix") @RequestParam url: String): String {
        return linkFixerService.fixLink(url)
    }
}
