package com.dezdeqness.contract.auth

import java.io.IOException

class SessionExpiredException : IOException("Session expired, login is required")
