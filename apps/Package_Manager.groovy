/**
 *
 *  Hubitat Package Manager v1.9.17
 *
 *  Copyright 2020 Dominick Meglio
 *
 *    If you find this useful, donations are always appreciated 
 *    https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=7LBRPJRLJSDDN&source=url
 *
 *
 *
 *    csteele v1.9.17   Clarify the download summary when HPM is deferred to its separate self-update.
 *                         Avoid editor login when HPM is the only update.
 *                         Correct custom-repository navigation/removal, file-manager download failures, update labels and
 *                         notification state, and several user-facing spelling errors.
 *                         Add Select All to Match Up results.
 *                         Preserve OAuth state during app upgrades without re-reading large source, and always clear Repair progress.
 *    mavrrick           Fix for Beta Bundle Repair.
 *    csteele v1.9.16   Use the platform updateSelfFromUrl method on Hubitat Platform v2.5.3.103 and newer so
 *                         HPM source replacement is deferred until the self-update invocation exits.
 *                         Retain the asynchronous editor fallback for older platforms and recover
 *                         missing manifest handoff state during the transition from v1.9.15.
 *    csteele v1.9.15   Correct automatic-update failure notifications so the generic message is sent
 *                         when per-package notifications are disabled, without duplicating it when
 *                         individual package failures are available.
 *    csteele v1.9.14   Process HPM self-updates last in a separate asynchronous invocation, preventing
 *                         old compiled code from continuing after HPM replaces and recompiles itself.
 *                         Commit the HPM manifest and version only after the editor callback confirms success.
 *                         Remove the premature HPM-upgraded log and version event from the download phase.
 *    csteele v1.9.13   Added code to address Issue #22: Large app updates
 *                         Added pre-flight check for Apps and Drivers in use during uninstall, requiring 2.3.6.126 and newer Platform
 *                         Null safe when Package is in use during uninstall
 *                         Corrected text and binary file restoration during uninstall rollback
 *    csteele v1.9.12   Added "menu" to definition metadata.
 *                         Added maintained by CSteele to banner.
 *    jono    v1.9.12   During update, self-heal stale/removed app & driver heIDs cached in state.manifests
 *                         (e.g. left behind after a driver was deleted/reinstalled on the hub, or removed
 *                         entirely outside of HPM) instead of crashing with "Stream closed" and rolling
 *                         back the whole update; look up the current heID by name, or mark the item as
 *                         not installed if it's genuinely gone. Fixed a rollback NPE caused by
 *                         completedActions["bundleInstalls"] tracking the wrong variable.
 *    csteele v1.9.11   Borrowing from a PR by neeravmodi, added a list of Apps and Drivers that are not managed by HPM.
 *    mavrrick 1.9.10   Enhanced file processing to allow for a binary file download when new tag is specified and 'binary' is used.
 *    csteele  v1.9.9   UpgradeApp() moved to the Top to remediate HPM crashing during Upgrade of itself due to the methods moving post-upgrade.
 *                         Replaced "Fast Search" algorithm to also use fuzzy, thus eliminating the need for two choices. Delete Azure query.
 *                         Created an external Fast-Track Match Up tool. Default on but Optional. 
 *    mavrrick v1.9.8   Fix issue with "shouldInstallBeta" and "getItemDownloadLocation" methods
 *                         Added ability to install items with beta turned on. Update needed values accordingly
 *                         Updated Release Notes for install to display proper release info based on selection of Beta flag during install
 *    mavrrick v1.9.7   Add ability to individually select apps/packages to include Beta Channels
 *    csteele  v1.9.7      display Release Notes for Installs (prefInstallVerify)
 *    mavrrick v1.9.6	Update to allow separate release notes for Stable and Beta Release
 *				   Updated ability to list installed bundle files from View Apps and Driver Page
 *                         Make Bundles upgradeable on their own
 *    csteele v1.9.5    Take advantage of v2.3.4 deleteHubFile() 
 *    csteele v1.9.4    Take advantage of v2.3.4 uploadHubFile() 
 *    csteele v1.9.3    improved displayHeader to include the Main Menu Option selected
 *                         refactored delete app to use new endpoint
 *    csteele v1.9.2    added 'Connection': 'keep-alive' to install/uninstall Apps, Drivers and Bundles
 *                         extended timeout to 7 min (420 seconds) 
 *                         Take advantage of v2.3.8 Bundle install/uninstall 
 *    csteele v1.9.1    updatePackage() ignores blank app or driver definitions
 *                         Take advantage of endpoints in v2.3.7 for app and driver uninstall 
 *                         take advantage of endpoint for driver code list in v2.3.6 
 *                         clarify "failed download" error message with App or Driver hint
 *                         change updateTime to be NOT the 00 second
 *                         extended installBundle() timeout to 5 min (300 seconds)
 *    csteele v1.9.0    Install 'location:' can't be empty.
 *                         add color to download icon 
 *                         take advantage of endpoint for app code list in v2.3.6 
 *    csteele v1.8.11    merge of: Add support for hub SSL (HTTPS) from kevdliu PR 
 *    csteele v1.8.10    correct File where contents are HTML [installFile() & uninstallFile()]
 *                         fix for default installBundle()  (tomw)
 *    csteele v1.8.9     allow required: true as string also
 *                         fix for a ProBundle install (a)
 *    csteele v1.8.8     check for Null for Invalid Category & Tags
 *                         log.error changed to log.warn where the event was handled
 *                         detect/delete missing Repositories
 *    csteele v1.8.7     fix to Update bundle. (birdslikewires)
 *    csteele v1.8.6     Un-Match added
 *                         moved Bundles before Apps/Drivers for Install and Repair
 *                         included Bundles into modify
 *    csteele v1.8.5     Bundles support added
 *    csteele v1.8.4     Migrated to HubitatCommunity
 *                         added txtEnable to silence log.info messages
 *                         use httpS for Fast Search
 *    csteele v1.8.3     No change here. Changes were to Dominic's repo to cause an upgrade to here
 *    csteele v1.8.2.A   Converted to using HubitatCommunity.com as the search resource. [Lines 66-67 & 379-380]
 *                         added footer to display version and copyright fields
 *                         added feature to identify Azure search vs sql search
 */

	public static String version()      {  return "v1.9.17"  }
	def getThisCopyright(){"&copy; 2020 Dominick Meglio"}

definition(
	name: "Hubitat Package Manager",
	namespace: "dcm.hpm",
	author: "Dominick Meglio",
	description: "Provides a utility to maintain the apps and drivers on your Hubitat making both installation and updates easier",
	category: "My Apps",
	menu: "Apps", // Available options are: "Integrations", "Automations", or "Apps"
	importUrl: "https://raw.githubusercontent.com/HubitatCommunity/hubitatpackagemanager/main/apps/Package_Manager.groovy",
	documentationLink: "https://hubitatpackagemanager.hubitatcommunity.com/",
	iconUrl: "",
	iconX2Url: "",
	iconX3Url: "",
	singleInstance: true)

preferences {
	page(name: "prefSettings")
	page(name: "prefOptions")
	page(name: "prefPkgInstall")
	page(name: "prefPkgInstallUrl")
	page(name: "prefInstallRepositorySearch")
	page(name: "prefInstallRepositorySearchResults")
	page(name: "prefPkgInstallRepository")
	page(name: "prefPkgInstallRepositoryChoose")
	page(name: "prefPkgModify")
	page(name: "prefPkgRepair")
	page(name: "prefPkgRepairExecute")
	page(name: "prefPkgUpdate")
	page(name: "prefPkgUninstall")
	page(name: "prefInstallChoices")
	page(name: "prefInstallVerify")
	page(name: "prefInstall")
	page(name: "prefPkgModifyChoices")
	page(name: "prefVerifyPackageChanges")
	page(name: "prefMakePackageChanges")
	page(name: "prefPkgUninstallConfirm")
	page(name: "prefUninstall")
	page(name: "prefPkgVerifyUpdates")
	page(name: "prefPkgUpdatesComplete")
	page(name: "prefPkgMatchUp")
	page(name: "prefPkgMatchUpVerify")
	page(name: "prefPkgMatchUpComplete")
	page(name: "prefPkgView")
	page(name: "prefPkgUnMatch")
	page(name: "prefPkgUnMatchVerify")
	page(name: "prefPkgUnMatchComplete")
	page(name: "prefPkgViewUnmanaged")
	page(name: "prefError")
}

import groovy.transform.Field
import java.util.regex.Matcher

@Field static String repositoryListing	= "https://raw.githubusercontent.com/HubitatCommunity/hubitat-packagerepositories/master/repositories.json"
@Field static String settingsFile   	= "https://raw.githubusercontent.com/HubitatCommunity/hubitat-packagerepositories/master/settings.json"
@Field static String searchApiUrl		= "https://hubitatpackagemanager.hubitatcommunity.com/searchHPMpkgs2.php"
@Field static String preBuiltUrl		= "https://hubitatpackagemanager.hubitatcommunity.com/hpmRepoCache.php"
@Field static List categories = []
@Field static List allPackages = []
@Field static def completedActions = [:]
@Field static def manifestForRollback = null

@Field static def downloadQueue = [:]
@Field static Integer maxDownloadQueueSize = 10


@Field static String installAction = ""
@Field static String installMode = ""
@Field static String statusMessage = ""
@Field static String errorTitle = ""
@Field static String errorMessage = ""
@Field static Boolean errorOccurred = false
@Field static def packagesWithUpdates = [:]
@Field static def optionalItemsToShow = [:]
@Field static def updateDetails = [:]


@Field static List appsToInstallForModify = []
@Field static List appsToUninstallForModify = []
@Field static List driversToInstallForModify = []
@Field static List driversToUninstallForModify = []
@Field static List packagesMatchingInstalledEntries = []

@Field static List iconTags = ["ZWave", "Zigbee", "Cloud", "LAN", "Matter"]
@Field static String srchSrcTxt = ""

// method moved to the Top to possibly remediate HPM crashing during Upgrade of itself.
def upgradeApp(id,appCode) {
	return withHttpRetry("Error upgrading app", 2, 1000) {
		def originalVersion = getAppVersion(id)
		def originalLastModified
		def metadataParams = [
			uri: getBaseUrl(),
			path: "/hub2/userAppTypes",
			headers: [
				"Cookie": state.cookie
			],
			timeout: 30,
			ignoreSSLIssues: true
		]
		httpGet(metadataParams) { resp ->
			originalLastModified = resp.data?.find { it.id?.toString() == id?.toString() }?.lastModified?.toString()
		}
		if (!originalLastModified)
			throw new IllegalStateException("Error retrieving app editor metadata for ${id}: response did not contain lastModified")
		def params = [
			uri: getBaseUrl(),
			path: "/app/ajax/update",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
				"Connection": 'keep-alive',
				"Cookie": state.cookie
			],
			body: [
				id: id,
				version: originalVersion,
				source: appCode
			],
			timeout: 420,
			ignoreSSLIssues: true
		]
		def result = false
		try {
			httpPost(params) { resp ->
				result = resp.data.status == "success"
				if (!result) {
					try { log.error "Error upgrading app ${id}: server responded with non-success status, full response: ${resp.data}" } catch (ignored) {}
					recordLastUpgradeError("Error upgrading app ${id}: non-success status, full response: ${resp.data}")
				}
			}
		}
		catch (e) {
			def timeoutCause = e
			while (timeoutCause != null && !(timeoutCause instanceof java.net.SocketTimeoutException))
				timeoutCause = timeoutCause.cause
			if (!(timeoutCause instanceof java.net.SocketTimeoutException) || !timeoutCause.message?.toLowerCase()?.contains("read timed out"))
				throw e
			return waitForAppVersionChange(id, originalVersion, originalLastModified)
		}
		result
	}
}

// HPM must update itself from a separate invocation. On platform 2.5.3.103 and newer,
// updateSelfFromUrl defers the source swap until this invocation exits. Older platforms
// retain the asynchronous editor fallback.
def performHpmSelfUpdate() {
	def pending = atomicState.pendingHpmSelfUpdate ?: state.pendingHpmSelfUpdate
	if (!pending?.packageLocation) {
		log.warn "HPM self-update was scheduled without pending update state"
		atomicState.backgroundActionInProgress = false
		return
	}

	try {
		def manifest = getJSONFile(pending.packageLocation)
		if (manifest == null) {
			finishHpmSelfUpdateFailure("The HPM manifest ${pending.packageLocation} could not be downloaded")
			return
		}
		if (shouldInstallBeta(manifest)) {
			def betaManifest = getJSONFile(getItemDownloadLocation(manifest))
			if (betaManifest != null) {
				manifest = betaManifest
				manifest.beta = true
			}
			else
				manifest.beta = false
		}
		else
			manifest.beta = false

		def installedManifest = state.manifests[pending.packageLocation]
		def installedHpmApp = installedManifest?.apps?.find { it.heID != null }
		def hpmApp = manifest.apps?.find { it.id == installedHpmApp?.id }
		if (installedHpmApp == null || hpmApp == null) {
			finishHpmSelfUpdateFailure("The installed or downloaded HPM manifest does not contain the HPM app")
			return
		}
		hpmApp.beta = shouldInstallBeta(hpmApp)
		copyInstalledItemsToNewManifest(installedManifest, manifest)

		def sourceLocation = getItemDownloadLocation(hpmApp)
		if (verifyHEVersion("2.5.3.103")) {
			setBackgroundStatusMessage("Upgrading ${hpmApp.name}")
			logDebug "Submitting HPM self-update through updateSelfFromUrl; this invocation will now end"
			def updateAccepted = updateSelfFromUrl(sourceLocation)
			if (!updateAccepted) {
				finishHpmSelfUpdateFailure("Hubitat rejected the HPM self-update from ${sourceLocation}")
				return
			}

			finishHpmSelfUpdateSuccess(pending + [manifest: manifest], "HPM self-update accepted by updateSelfFromUrl")
			return
		}

		if (!login()) {
			finishHpmSelfUpdateFailure("Error logging in to the hub")
			return
		}

		def resolvedHeID = resolveCurrentHeID(getAppList(), installedHpmApp.heID, hpmApp.name)
		if (resolvedHeID == null) {
			finishHpmSelfUpdateFailure("The HPM app editor entry could not be found")
			return
		}
		installedHpmApp.heID = resolvedHeID
		hpmApp.heID = resolvedHeID

		setBackgroundStatusMessage("Downloading ${hpmApp.name}")
		def sourceCode = downloadFile(sourceLocation)
		if (sourceCode == null) {
			finishHpmSelfUpdateFailure("The HPM source ${sourceLocation} could not be downloaded")
			return
		}

		atomicState.pendingHpmSelfUpdate = pending + [manifest: manifest]
		def editorVersion = getAppVersion(resolvedHeID)
		def formBody = "id=${java.net.URLEncoder.encode(resolvedHeID.toString(), 'UTF-8')}" +
			"&version=${java.net.URLEncoder.encode(editorVersion.toString(), 'UTF-8')}" +
			"&source=${java.net.URLEncoder.encode(sourceCode, 'UTF-8')}"

		def params = [
			uri: getBaseUrl(),
			path: "/app/ajax/update",
			contentType: "application/json",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
				"Connection": "keep-alive",
				"Cookie": state.cookie
			],
			body: formBody,
			timeout: 300,
			ignoreSSLIssues: true
		]

		setBackgroundStatusMessage("Upgrading ${hpmApp.name}")
		logDebug "Submitting HPM self-update request; this invocation will now end"
		asynchttpPost("hpmSelfUpdateComplete", params)
		return
	}
	catch (e) {
		finishHpmSelfUpdateFailure("Unable to submit the HPM self-update: ${describeHttpError(e)}")
	}
}

// This callback is deliberately stable and runs as a fresh invocation. If the editor
// accepted the new source, Hubitat resolves this method from the newly compiled app.
def hpmSelfUpdateComplete(resp, data) {
	def httpStatus
	def responseData
	def responseHasError = false
	try { httpStatus = resp.getStatus() } catch (ignored) { }
	try { responseHasError = resp.hasError() } catch (ignored) { }
	try { responseData = resp.json } catch (ignored) { }
	if (responseData == null) {
		try { responseData = resp.getData() } catch (ignored) { }
	}

	def responseText = responseData?.toString()
	def editorReportedSuccess = (responseData instanceof Map && responseData.status == "success") ||
		responseText?.contains('"status":"success"') ||
		responseText?.contains('status:success')
	def httpSucceeded = httpStatus != null && httpStatus >= 200 && httpStatus < 300
	def succeeded = !responseHasError && httpSucceeded && editorReportedSuccess
	if (!succeeded) {
		finishHpmSelfUpdateFailure("HPM editor update failed: HTTP ${httpStatus}, response ${responseText}")
		return
	}

	def pending = atomicState.pendingHpmSelfUpdate ?: state.pendingHpmSelfUpdate
	if (!pending?.packageLocation || !pending?.manifest) {
		pending = recoverHpmSelfUpdateState(pending)
		if (!pending?.packageLocation || !pending?.manifest) {
			finishHpmSelfUpdateFailure("HPM editor update succeeded but pending manifest state was missing")
			return
		}
		logDebug "Recovered missing HPM self-update manifest state after editor update"
	}

	finishHpmSelfUpdateSuccess(pending, "HPM self-update callback confirmed")
}

// The release which introduces updateSelfFromUrl must itself arrive through the old
// editor endpoint. Recover from the known state handoff race during that final transition.
def recoverHpmSelfUpdateState(pending) {
	def packageLocation = pending?.packageLocation ?: state.repositoryListingJSON?.hpm?.location
	if (!packageLocation)
		return null

	def manifest = getJSONFile(packageLocation)
	if (manifest == null)
		return null
	if (shouldInstallBeta(manifest)) {
		def betaManifest = getJSONFile(getItemDownloadLocation(manifest))
		if (betaManifest != null) {
			manifest = betaManifest
			manifest.beta = true
		}
		else
			manifest.beta = false
	}
	else
		manifest.beta = false

	def installedManifest = state.manifests[packageLocation]
	if (installedManifest != null)
		copyInstalledItemsToNewManifest(installedManifest, manifest)
	return (pending ?: [:]) + [packageLocation: packageLocation, manifest: manifest]
}

def finishHpmSelfUpdateSuccess(pending, confirmationMessage) {
	state.manifests[pending.packageLocation] = pending.manifest
	minimizeStoredManifests()
	sendLocationEvent(name: "hpmVersion", value: pending.manifest.version)
	state.updatesNotified = false
	atomicState.remove("pendingHpmSelfUpdate")
	state.remove("pendingHpmSelfUpdate")
	logDebug "${confirmationMessage} v${pending.manifest.version}"
	logDebug "Updates complete"
	if (pending.runInBackground == true) {
		if (notifyOnSuccess) {
			def notificationText = notifySpecificPackages ?
				"Hubitat Package Manager was updated successfully" :
				"The packages were updated successfully"
			notifyUpdateSuccessDevices*.deviceNotification(buildNotification(notificationText))
		}
	}
	else
		atomicState.backgroundActionInProgress = false
}

def finishHpmSelfUpdateFailure(message) {
	def pending = atomicState.pendingHpmSelfUpdate ?: state.pendingHpmSelfUpdate
	try { log.error message } catch (ignored) { }
	recordLastUpgradeError(message)
	atomicState.remove("pendingHpmSelfUpdate")
	state.remove("pendingHpmSelfUpdate")
	if (pending?.runInBackground == true) {
		if (notifyOnFailure)
			notifyUpdateFailureDevices*.deviceNotification(buildNotification("Hubitat Package Manager failed to update. Check the logs for more information"))
		app.updateLabel("Hubitat Package Manager <span style='color:green'>Updates Available</span>")
	}
	else {
		triggerError("HPM Self-Update Failed", message, false)
		atomicState.backgroundActionInProgress = false
	}
}

def installed() {
	initialize()
}

def updated() {
	unschedule()
	initialize()
}

def initialize() {
	def timeOfDayForUpdateChecks
	if (updateCheckTime == null)
		timeOfDayForUpdateChecks = timeToday("00:00")
	else
		timeOfDayForUpdateChecks = timeToday(updateCheckTime, location.timeZone)
	schedule("13 ${timeOfDayForUpdateChecks.minutes} ${timeOfDayForUpdateChecks.hours} ? * *", checkForUpdates)

	performMigrations()
}

def uninstalled() {
	log.warn "uninstalling app"
	unschedule()
}

def appButtonHandler(btn) {
	switch (btn) {
		case "btnMainMenu":
			state.mainMenu = true
			break
		case "btnBack":
			state.back = true
			break
		case "btnAddRepo":
			state.customRepo = true
			break
		case "btnUnMatch":
			state.UnMatch = true
			break
		case "btnPkgUnmanaged":
			state.UnManaged = true
			break
		case "btnSelectAllMatches":
			app.updateSetting("pkgMatches", (state.matchUpSelectionOptions ?: []) as List)
			break
		case ~/^btnDeleteRepo(\d+)/:
			deleteCustomRepository(Matcher.lastMatcher[0][1].toInteger())
			break
	}
}


def prefOptions() {
	state.remove("mainMenu")

	if (state.customRepo && customRepo != "" && customRepo != null) {
		def repoListing = getJSONFile(customRepo)
		if (repoListing == null) {
			clearStateSettings(true)
			return buildErrorPage("Error loading repository", "The repository file you specified could not be loaded.")
		}
		else {
			installedRepositories << customRepo
			if (state.customRepositories == null)
				state.customRepositories = [:]
			if (state.customRepositories[customRepo] == null)
				state.customRepositories << ["${customRepo}":repoListing.author]
		}
	}

	if (state.firstRun == true)
		return prefPkgMatchUp()
	else {
		clearStateSettings(true)
		initialize()
		installHPMManifest()
	}
	if (installedRepositories == null) {
		logDebug "No installed repositories, grabbing all"
		def repos = [] as List
		state.repositoryListingJSON.repositories.each { it -> repos << it.location }
		app.updateSetting("installedRepositories", repos)
	}

	state.categoriesAndTags = loadSettingsFile()
	return dynamicPage(name: "prefOptions", title: "", install: true, uninstall: false) {
		displayHeader()

		if (isHubSecurityEnabled() && !hpmSecurity) {
			section {
				paragraph "<b>Hub Security appears to be enabled but is not configured in HPM. Please configure hub security."
			}
		}

		if (state.newRepoMessage != "") {
			section {
				paragraph state.newRepoMessage
				state.newRepoMessage = ""
			}
		}

		section {
			paragraph "What would you like to do?"
			href(name: "prefPkgInstall", title: "Install", required: false, page: "prefPkgInstall", description: "Install a new package.")
			href(name: "prefPkgUpdate", title: "Update", required: false, page: "prefPkgUpdate", description: "Check for updates for your installed packages.")
			href(name: "prefPkgModify", title: "Modify", required: false, page: "prefPkgModify", description: "Modify an already installed package. This allows you to add or remove optional components.")
			href(name: "prefPkgRepair", title: "Repair", required: false, page: "prefPkgRepair", description: "Repair a package by ensuring all of the newest versions are installed in case something went wrong.")
			href(name: "prefPkgUninstall", title: "Uninstall", required: false, page: "prefPkgUninstall", description: "Uninstall packages.")
			href(name: "prefPkgMatchUp", title: "Match Up", required: false, page: "prefPkgMatchUp", description: "Match up the apps and drivers you already have installed with packages available so that you can use the package manager to get future updates.")
			href(name: "prefPkgView", title: "View Apps and Drivers", required: false, page: "prefPkgView", description: "View the apps and drivers that are managed by packages.")
			href(name: "prefSettings", title: "Package Manager Settings", required: false, page: "prefSettings", params: [force:true], description: "Modify Hubitat Package Manager Settings.")
		}
		displayFooter()
	}
}

def prefSettings(params) {
	if (state.UnMatch)
		return prefPkgUnMatch()

	def showSettingsForSecurityEnablement = false
	state.newRepoMessage = ""
	if (state.manifests == null)
		state.manifests = [:]
	def pkgsToList = getInstalledPackages(false)
	performMigrations()
	if (updateRepositoryListing()?.size() > 0) {
		state.newRepoMessage = "<b>One or more new repositories have been added. You may want to do a Match Up to ensure all of your packages are detected.</b>"
	}

	if (isHubSecurityEnabled() && !hpmSecurity) {
		showSettingsForSecurityEnablement = true
	}

	installHPMManifest()
	if (app.getInstallationState() == "COMPLETE" && params?.force != true && !showSettingsForSecurityEnablement)
		return prefOptions()
	else {
		def showInstall = app.getInstallationState() == "INCOMPLETE"
		if (showInstall)
			state.firstRun = true
		return dynamicPage(name: "prefSettings", title: "", nextPage: "prefOptions", install: showInstall, uninstall: false) {
			displayHeader(' Settings')

			section ("<b>Hub Security</b>") {
				if (showSettingsForSecurityEnablement) {
					paragraph "<b>Hub Security appears to be enabled on your hub but is not enabled within HPM. Please configure hub security below</b>"
				}
				paragraph "In order to automatically install apps and drivers you must specify your Hubitat admin username and password if Hub Security is enabled."
				input "hpmSecurity", "bool", title: "Hub Security Enabled", submitOnChange: true
				if (hpmSecurity) {
					input "hpmUsername", "string", title: "Hub Security username", required: true
					input "hpmPassword", "password", title: "Hub Security password", required: true
				}

				paragraph "If you have SSL (HTTPS) enabled on your hub, you must enable the option below. If you're not sure, leave the option disabled."
				input "sslEnabled", "bool", title: "SSL (HTTPS) Enabled", submitOnChange: true

				if (showInstall)
					paragraph "Please click Done and restart the app to continue."
			}
			if (!state.firstRun) {
				section ("<b>General</b>") {
					input "debugOutput", "bool", title: "Enable debug logging", defaultValue: true
					input "txtEnable", "bool", title: "Enable text logging", defaultValue: true
					input "includeBetas", "bool", title: "When updating, install pre-release versions. Note: Pre-releases often include more bugs and should be considered beta software", defaultValue: false, submitOnChange: true
					if (includeBetas) {
						input "pkgBetaOn", "enum", title: "Choose which app/packages to enable Beta/Early Access code", options: pkgsToList.values(), multiple: true, required: true
					}
				}
				section {
					paragraph "<p><hr></p><b>Package Updates</b>"
					input "updateCheckTime", "time", title: "Specify what time update checking should be performed", defaultValue: "00:00", required: true

					input "notifyUpdatesAvailable", "bool", title: "Notify me when updates are available", submitOnChange: true
					if (notifyUpdatesAvailable)
						input "notifyDevices", "capability.notification", title: "Devices to notify", required: true, multiple: true

					input "autoUpdateMode", "enum", title: "Install updates automatically when", options: ["Always":"Always", "Never":"Never", "Include":"Only those I list", "Exclude":"All packages except the ones I list"], submitOnChange: true
					if (autoUpdateMode != "Never") {
						if (autoUpdateMode == "Include") {
							def listOfPackages = getInstalledPackages(false)
							input "appsToAutoUpdate", "enum", title: "Which packages should be automatically updated?", required: true, multiple: true, options:listOfPackages
						}
						else if (autoUpdateMode == "Exclude") {
							def listOfPackages = getInstalledPackages(false)
							input "appsNotToAutoUpdate", "enum", title: "Which packages should NOT be automatically updated?", required: true, multiple: true, options:listOfPackages
						}

						input "notifyOnSuccess", "bool", title: "Notify me if automatic updates are successful", submitOnChange: true
						if (notifyOnSuccess)
							input "notifyUpdateSuccessDevices", "capability.notification", title: "Devices to notify", required: true, multiple: true
						input "notifyOnFailure", "bool", title: "Notify me if automatic updates are unsuccessful", submitOnChange: true
						if (notifyOnFailure)
							input "notifyUpdateFailureDevices", "capability.notification", title: "Devices to notify", required: true, multiple: true
					}

					if (notifyUpdatesAvailable || notifyOnSuccess || notifyOnFailure)
						input "notifyIncludeHubName", "bool", title: "Include hub name in notifications", defaultValue: false
					if (notifyOnSuccess || notifyOnFailure)
						input "notifySpecificPackages", "bool", title: "Send notifications for each specific package", defaultValue: false
					paragraph "<hr>"
				}
				def reposToShow = [:]
				state.repositoryListingJSON.repositories.each { r -> reposToShow << ["${r.location}":r.name] }
				if (state.customRepositories != null)
					state.customRepositories.each { r -> reposToShow << ["${r.key}":r.value] }
				reposToShow = reposToShow.sort { r -> r.value }
				section ("<b>Repositories</b>") {
					input "installedRepositories", "enum", title: "Available repositories", options: reposToShow, multiple: true, required: true

					if (state.customRepositories && state.customRepositories.size()) {
						def i = 0
						for (customRepo in state.customRepositories.keySet()) {
							paragraph "${state.customRepositories[customRepo]} - ${customRepo}", width: 10
							input "btnDeleteRepo${i}", "button", title: "Remove", width: 2
							i++
						}
					}

					if (!state.customRepo)
						input "btnAddRepo", "button", title: "Add a Custom Repository", submitOnChange: false
					if (state.customRepo)
						input "customRepo", "text", title: "Enter the URL of the repository's directory listing file", required: true
					paragraph "<hr>"
				}
				section ("<b>Un-Match a Package</b>") {
					paragraph "Un-Match selected Apps or Drivers by removing the cached manifest. Follow this step with a Match Up to install the latest Manifest. This feature is best used by experienced users. Or when instructed by the owner of a Package due to a change they made in their Manifest structure."
					input "btnUnMatch", "button", title: "Remove a Matched Package"
				}
			}
		}
	}
}

// Install a package pathway
def prefPkgInstall() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgInstall"
	app.updateSetting("installBeta", false)

	return dynamicPage(name: "prefPkgInstall", title: "", install: true, uninstall: false) {
		displayHeader(' Install')
		section {
			paragraph "<b>Install a Package</b>"
			paragraph "How would you like to install this package?"
			href(name: "prefInstallRepositorySearch", title: "Search by Keywords", required: false, page: "prefInstallRepositorySearch", description: "<b>Search for packages by searching for keywords. </b>This will only include the standard repositories, <i>not</i> custom repositories.")
			href(name: "prefPkgInstallRepository", title: "Browse by Tags", required: false, page: "prefPkgInstallRepository", description: "<b>Choose a package from a repository browsing by tags. </b>This will include both the standard repositories and any custom repositories you have setup.")
			href(name: "prefPkgInstallUrl", title: "From a URL", required: false, page: "prefPkgInstallUrl", description: "<b>Install a package using a URL to a specific package. </b>This is an advanced feature, only use it if you know how to find a package's manifest manually.")

		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefInstallRepositorySearch() {
	if (state.mainMenu)
		return prefOptions()
	state.remove("back")
	logDebug "prefInstallRepositorySearch"
	installMode = "search"

	return dynamicPage(name: "prefInstallRepositorySearch", title: "", nextPage: "prefInstallRepositorySearchResults", install: false, uninstall: false) {
		displayHeader(' Install')
		section {
			paragraph "<b>Search</b>"
			input "pkgSearch", "text", title: "Enter your search criteria", required: true
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefInstallRepositorySearchResults() {
	if (state.mainMenu)
		return prefOptions()
	if (state.back)
		return prefInstallRepositorySearch()
	logDebug "prefInstallRepositorySearchResults"
	installMode = "search"

	def params = [
		uri: searchApiUrl,
		contentType: "application/json",
		requestContentType: "application/json",
		body: [
			"operationName": null,
			"variables": [
				"searchQuery": pkgSearch
			],
			"query": 'query Search($searchQuery: String) { repositories { author, gitHubUrl, payPalUrl, packages (search: $searchQuery) {name, description, location, tags}}}'
		]
	]

	def result = null
	httpPost(params) { resp ->
		result = resp.data
	}

	if (result?.data?.repositories) {
		def searchResults = []
		for (repo in result.data.repositories) {
			for (packageItem in repo.packages) {
				def pkg_tags = packageItem.tags[1..-2].tokenize(',')
				packageItem.tags = pkg_tags
				packageItem << [author: repo.author, gitHubUrl: repo.gitHubUrl, payPalUrl: repo.payPalUrl, installed: state.manifests[packageItem.location] != null]
				searchResults << packageItem
			}
		}
		searchResults = searchResults.sort { it -> it.name }
		return dynamicPage(name: "prefInstallRepositorySearch", title: "", nextPage: "prefInstallRepositorySearchResults", install: false, uninstall: false) {
			displayHeader(' Install')

			section {
				paragraph "<b>Search Results for ${pkgSearch}</b> by $srchSrcTxt Search"
				addCss()
			}
			section {
				if (searchResults.size() > 0) {
					def i = 0
					for (searchResult in searchResults) {
						renderPackageButton(searchResult,i)
						i++
					}
				}
				else
					paragraph "No matching packages were found. Click Back to return to the search screen."
			}
			section {
				paragraph "<hr>"
				input "btnMainMenu", "button", title: "Main Menu", width: 3
				input "btnBack", "button", title: "Back", width: 3
			}

		}
	}
}

def prefPkgInstallUrl() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgInstallUrl"
	installMode = "url"

	return dynamicPage(name: "prefPkgInstallUrl", title: "", nextPage: "prefInstallChoices", install: false, uninstall: false) {
		displayHeader(' Install')
		section {
			paragraph "<b>Install a Package from URL</b>"
			input "pkgInstall", "text", title: "Enter the URL of a package you wish to install (this should be a path to a <code>packageManifest.json</code> file).", required: true
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgInstallRepository() {
	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "prefPkgInstallRepository"
		atomicState.backgroundActionInProgress = true
		getMultipleJSONFiles(installedRepositories, performRepositoryRefreshComplete, performRepositoryRefreshStatus)
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefPkgInstallRepository", title: "", nextPage: "prefPkgInstallRepository", install: false, uninstall: false, refreshInterval: 2) {
			section {
				showHideNextButton(false)
				paragraph "<b>Install a Package</b>"
				paragraph "Refreshing repositories... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		installMode = "repository"
		return prefInstallChoices(null)
	}
}

def renderTags(pkgList) {
	def tags = []

	for (pkg in pkgList) {

		if (state.categoriesAndTags.categories.contains(pkg.category)) {
			if (!tags.contains(pkg.category))
				tags << pkg.category
		}
		else
			if (pkg.category?.trim()) { log.warn "Invalid category found: ${pkg.category} for ${pkg.location}" }
			for (tag in pkg.tags) {
				if (state.categoriesAndTags.tags.contains(tag)) {
					if (!tags.contains(tag))
						tags << tag
				}
			else
				if (tag?.trim()) { log.warn "Invalid tag found: ${tag} for ${pkg.location}" }
		}
	}
	tags = tags.sort()
	input "pkgTags", "enum", title: "Choose tag(s)", options: tags, submitOnChange: true, multiple: true
}

def renderSortBy() {
	input "pkgSortBy", "enum", title: "Sort By", options: ["Author", "Name"], submitOnChange: true, defaultValue: "Name"
}

def prefInstallChoices(params) {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefInstallChoices"

	return dynamicPage(name: "prefInstallChoices", title: "", nextPage: "prefInstallVerify", install: false, uninstall: false) {
		displayHeader(' Install')
		section {
			addCss()
			paragraph "<b>Install a Package from a Repository</b>"
			if (installMode == "repository" && params == null) {
				//input "pkgCategory", "enum", title: "Choose a category", options: categories, required: true, submitOnChange: true
				renderTags(allPackages)
				if(pkgTags) {
					renderSortBy()

					def matchingPackages = []
					for (pkg in allPackages) {
						if (state.manifests.containsKey(pkg.location)) {
							pkg.installed = true
						}
						if (pkgTags.contains(pkg.category) || pkg.tags.find { pkgTags.contains(it)}) {
							matchingPackages << pkg
						}
					}
					def sortedMatchingPackages
					if (pkgSortBy == "Name")
						 sortedMatchingPackages = matchingPackages.sort { x -> x.name }
					else
						sortedMatchingPackages = matchingPackages.sort { y -> y.author }

					if (sortedMatchingPackages.size() > 0) {
						def i = 0
						for (pkg in sortedMatchingPackages) {
							renderPackageButton(pkg,i)
							i++
						}
					}
					else
						paragraph "No matching packages were found. Please choose a different category."
					}
			}
		}

		if (installMode == "search" || (installMode == "repository" && params != null)) {
			pkgInstall = params.location
			app.updateSetting("pkgInstall", params.location)
			state.payPalUrl = params.payPalUrl
		}
		if(pkgInstall) {
			if (state.manifests == null)
			state.manifests = [:]
			def manifest = getJSONFile(pkgInstall)

			if (manifest == null) {
				return buildErrorPage("Invalid Package File", "${pkgInstall} does not appear to be a valid Hubitat Package or does not exist.")
			}
			if (state.manifests[pkgInstall] != null) {
				return buildErrorPage("Package Already Installed", "${pkgInstall} has already been installed. If you would like to look for upgrades, use the Update function.")
			}

			if (manifest.minimumHEVersion != null && !verifyHEVersion(manifest.minimumHEVersion)) {
				return buildErrorPage("Unsupported Hubitat Firmware", "Your Hubitat Elevation firmware is not supported. You are running ${location.hub.firmwareVersionString} and this package requires  at least ${manifest.minimumHEVersion}. Please upgrade your firmware to continue installing.")
			}
			else {
				def apps = getOptionalAppsFromManifest(manifest)
				def drivers = getOptionalDriversFromManifest(manifest)
				def bundles = getOptionalBundlesFromManifest(manifest)
				def title = "Choose the components to install"
				if (apps.size() == 0 && drivers.size() == 0)
				title = "Ready to install"

				section("${title}") {
					if (apps.size() > 0 || drivers.size() > 0 || bundles.size() > 0)
					paragraph "You are about to install <b>${manifest.packageName}</b>. This package includes some optional components. Please choose which ones you would like to include below. Click Next when you are ready."
					else
						paragraph "You are about to install <b>${manifest.packageName}</b>. Click next when you are ready."
					if (apps.size() > 0)
					input "appsToInstall", "enum", title: "Select the apps to install", options: apps, hideWhenEmpty: true, multiple: true
					if (drivers.size() > 0)
					input "driversToInstall", "enum", title: "Select the drivers to install", options: drivers, hideWhenEmpty: true, multiple: true
					if (bundles.size() > 0)
					input "bundlesToInstall", "enum", title: "Select the bundles to install", options: bundles, hideWhenEmpty: true, multiple: true
				}
			}
			section {
				if (manifest.toMapString().contains("betaVersion")) {
					input "installBeta", "bool", title: "Install beta package", defaultValue: false
				}
			}
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def getRepoName(location) {
	return state.repositoryListingJSON.repositories.find { it -> it.location == location }?.name
}

def performRepositoryRefreshStatus(uri, data) {
	def repoName = getRepoName(uri)
	setBackgroundStatusMessage("Refreshed ${repoName}")
}

def performRepositoryRefreshComplete(results, data) {
	allPackages = []
	categories = []

	for (uri in results.keySet()) {
		def repoName = getRepoName(uri)
		def result = results[uri]
		def fileContents = result.result
		if (fileContents == null) {
			setBackgroundStatusMessage("Unable to Refresh ${repoName}", "warn")
			continue
		}

		for (pkg in fileContents.packages) {
			def pkgDetails = [
				repository: repoName,
				author: fileContents.author,
				githubUrl: fileContents.gitHubUrl,
				payPalUrl: fileContents.payPalUrl,
				name: pkg.name,
				description: pkg.description,
				location: pkg.location,
				category: pkg.category,
				tags: pkg.tags
			]

			allPackages << pkgDetails
			if (!categories.contains(pkgDetails.category))
				categories << pkgDetails.category
		}
	}

	allPackages = allPackages.sort()
	categories = categories.sort()
	atomicState.backgroundActionInProgress = false
	logDebug "Repositories refreshed"
}

def prefInstallVerify() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefInstallVerify"

	if(!pkgInstall) return buildErrorPage("no package selected", "whats up?")	// pr #114
	atomicState.backgroundActionInProgress = null
	statusMessage = ""
	errorOccurred = null
	errorTitle = null
	errorMessage = null

	return dynamicPage(name: "prefInstallVerify", title: "", nextPage: "prefInstall", install: false, uninstall: false) {
		displayHeader(' Install')
		section {
			paragraph "<b>Ready to install</b>"
			def manifest = getJSONFile(pkgInstall)

			def pkgToInstall = "<ul>"
			def notes = (manifest.betaReleaseNotes && installBeta) ? manifest.betaReleaseNotes : manifest.releaseNotes
       		if (notes) {
					pkgToInstall += "<li>${manifest.packageName}"
					pkgToInstall += "<br>"
					pkgToInstall += "<textarea rows=6 class='mdl-textfield' readonly='true'>$notes</textarea>"
					pkgToInstall += "</li>"
					pkgToInstall += "</ul>"
       		}

			if (manifest.licenseFile) {
				def license = downloadFile(manifest.licenseFile)
				paragraph "By clicking next you accept the below license agreement:"
				paragraph "<textarea rows=20 class='mdl-textfield' readonly='true'>${license}</textarea>"
				paragraph "Click next to continue. This make take some time..."
			}
			else {
				paragraph "The following will be installed: ${pkgToInstall}"
				paragraph "Click the next button to install your selections. This may take some time..."
			}

			def primaryApp = manifest?.apps?.find { item -> item.primary == true }
			if (primaryApp)
				input "launchInstaller", "bool", defaultValue: true, title: "Configure the installed package after installation completes."

		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefInstall() {
	if (state.mainMenu)
		return prefOptions()
	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "prefInstall"
		logDebug "Install beginning"
		atomicState.backgroundActionInProgress = true
		runInMillis(1,performInstallation)
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefInstall", title: "", nextPage: "prefInstall", install: false, uninstall: false, refreshInterval: 2) {
			displayHeader(' Install')
			section {
				showHideNextButton(false)
				paragraph "<b>Installing</b>"
				paragraph "Your installation is currently in progress... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		def primaryApp = state.manifests[pkgInstall]?.apps?.find {it -> it.primary == true }
		if (primaryApp == null || !launchInstaller) {
			return complete("Installation complete", "The package was successfully installed, click Next to return to the Main Menu.")
		}
		else {
			return complete("Installation complete", "The package was successfully installed, click Next to configure your new package.", false, primaryApp.heID)
		}
	}
}

def performInstallation() {
	if (!login())
		return triggerError("Error logging in to hub", "An error occurred logging into the hub. Please verify your Hub Security username and password.", false)

	def manifest = getJSONFile(pkgInstall)
	if (installBeta){
		if (!includeBetas) {
			app.updateSetting("includeBetas", true)
		}
		if (!pkgBetaOn) {
			List tmp = [manifest.packageName]
			app.updateSetting("pkgBetaOn", tmp as List)
		} 
		else {
			curretSetting = app.getSetting("pkgBetaOn")
			log.warn "curretSetting is set to ${curretSetting}"
			curretSetting.add(manifest.packageName)
			app.updateSetting("pkgBetaOn", curretSetting)
		}
	}

	if (shouldInstallBeta(manifest)) {
		manifest = getJSONFile(getItemDownloadLocation(manifest))
		manifest.beta = true
	}
	else
		manifest.beta = false

	state.manifests[pkgInstall] = manifest
	state.manifests[pkgInstall].payPalUrl = state.payPalUrl
	state.payPalUrl = null
	minimizeStoredManifests()

	// Download all files first to reduce the chances of a network error
	def appFiles = [:]
	def driverFiles = [:]
	def fileManagerFiles = [:]
	def bundleFiles = [:]
	def fileMgrResults = downloadFileManagerFiles(manifest)
	if (fileMgrResults.success)
		fileManagerFiles = fileMgrResults.files
	else
		return triggerError("Failed download of file", "An error occurred downloading ${fileMgrResults.name}", false)

	def requiredApps = getRequiredAppsFromManifest(manifest)
	def requiredDrivers = getRequiredDriversFromManifest(manifest)
	def requiredBundles = getRequiredBundlesFromManifest(manifest)

	for (requiredApp in requiredApps) {							// required = true
		def location = getItemDownloadLocation(requiredApp.value)
		setBackgroundStatusMessage("Downloading ${requiredApp.value.name}")
		def fileContents = downloadFile(location)
		if (fileContents == null) {
			state.manifests.remove(pkgInstall)
			return triggerError("Failed download of required app file", "An error occurred downloading ${location}", false)
		}
		appFiles[location] = fileContents
	}

	for (appToInstall in appsToInstall) {						// required = false (aka optional)
		def matchedApp = manifest.apps.find { it.id == appToInstall}
		if (matchedApp != null) {
			def location = getItemDownloadLocation(matchedApp)
			setBackgroundStatusMessage("Downloading ${matchedApp.name}")
			def fileContents = downloadFile(location)
			if (fileContents == null) {
				state.manifests.remove(pkgInstall)
				return triggerError("Failed download of app file", "An error occurred downloading ${location}", false)
			}
			appFiles[location] = fileContents
		}
	}

	for (requiredDriver in requiredDrivers) {						// required = true
		def location = getItemDownloadLocation(requiredDriver.value)
		setBackgroundStatusMessage("Downloading ${requiredDriver.value.name}")
		def fileContents = downloadFile(location)
		if (fileContents == null) {
			state.manifests.remove(pkgInstall)
			return triggerError("Failed download of required driver file", "An error occurred downloading ${location}", false)
		}
		driverFiles[location] = fileContents
	}

	for (driverToInstall in driversToInstall) {					// required = false (aka optional)
		def matchedDriver = manifest.drivers.find { it.id == driverToInstall}
		if (matchedDriver != null) {
			def location = getItemDownloadLocation(matchedDriver)
			setBackgroundStatusMessage("Downloading ${matchedDriver.name}")
			def fileContents = downloadFile(location)
			if (fileContents == null) {
				state.manifests.remove(pkgInstall)
				return triggerError("Failed download of driver file", "An error occurred downloading ${location}", false)
			}
			driverFiles[location] = fileContents
		}
	}

	initializeRollbackState("install")
	// All files downloaded, execute installs
	for (bundleToInstall in requiredBundles) {					// required = true
		def location = getItemDownloadLocation(bundleToInstall.value)
		setBackgroundStatusMessage("Installing ${bundleToInstall.value.name} from $location")
		if (!installBundle(location, false)) {
			state.manifests.remove(pkgInstall)
			return rollback("Failed to install bundle ${bundleToInstall.value.name} using ${location}. Please notify the package developer.", false)
		}
      	bundleToInstall.value.beta = shouldInstallBeta(bundleToInstall.value)
	}

	for (bundleToInstall in bundlesToInstall) {					// required = false (aka optional)
		def matchedBundle = manifest.bundles.find { it.id == bundleToInstall}
		if (matchedBundle != null) {
			def location = getItemDownloadLocation(matchedBundle)
			def primary = matchedBundle.primary ?: false
			setBackgroundStatusMessage("Installing ${matchedBundle.name} from $location")
			if (!installBundle(location, primary)) {
				state.manifests.remove(pkgInstall)
				return rollback("Failed to install bundle ${matchedBundle.name} using ${location}. Please notify the package developer.", false)
			}
		}
      	bundleToInstall.value.beta = shouldInstallBeta(bundleToInstall.value)
	}

	for (requiredApp in requiredApps) {							// required = true
		def location = getItemDownloadLocation(requiredApp.value)
		setBackgroundStatusMessage("Installing ${requiredApp.value.name}")
		def id = installApp(appFiles[location])
		if (id == null) {
			state.manifests.remove(pkgInstall)
			return rollback("Failed to install app ${location}. Please notify the package developer.", false)
		}
		requiredApp.value.heID = id
		requiredApp.value.beta = shouldInstallBeta(requiredApp.value)
		if (requiredApp.value.oauth)
			enableOAuth(requiredApp.value.heID)
	}

	for (appToInstall in appsToInstall) {						// required = false (aka optional)
		def matchedApp = manifest.apps.find { it.id == appToInstall}
		if (matchedApp != null) {
			def location = getItemDownloadLocation(matchedApp)
			setBackgroundStatusMessage("Installing ${matchedApp.name}")
			def id = installApp(appFiles[location])
			if (id == null) {
				state.manifests.remove(pkgInstall)
				return rollback("Failed to install app ${location}. Please notify the package developer.", false)
			}
			matchedApp.heID = id
			matchedApp.beta = shouldInstallBeta(matchedApp)
			if (matchedApp.oauth)
				enableOAuth(matchedApp.heID)
		}
	}

	for (requiredDriver in requiredDrivers) {						// required = true
		def location = getItemDownloadLocation(requiredDriver.value)
		setBackgroundStatusMessage("Installing ${requiredDriver.value.name}")
		def id = installDriver(driverFiles[location])
		if (id == null) {
			state.manifests.remove(pkgInstall)
			return rollback("Failed to install driver ${location}. Please notify the package developer.", false)
		}
		requiredDriver.value.heID = id
		requiredDriver.value.beta = shouldInstallBeta(requiredDriver.value)
	}

	for (driverToInstall in driversToInstall) {					// required = false (aka optional)
		def matchedDriver = manifest.drivers.find { it.id == driverToInstall}
		if (matchedDriver != null) {
			def location = getItemDownloadLocation(matchedDriver)
			setBackgroundStatusMessage("Installing ${matchedDriver.name}")
			def id = installDriver(driverFiles[location])
			if (id == null) {
				state.manifests.remove(pkgInstall)
				return rollback("Failed to install driver ${location}. Please notify the package developer.", false)
			}
			matchedDriver.heID = id
			matchedDriver.beta = shouldInstallBeta(matchedDriver)
		}
	}

	for (fileToInstall in manifest.files) {
		def txType = fileToInstall.transferType
		def location = getItemDownloadLocation(fileToInstall)
		def fileContents = fileManagerFiles[location]
		setBackgroundStatusMessage("Installing ${location}")

		def fileInstaller = (txType == "binary") ? this.&installFileBinary : this.&installFile
		if (!fileInstaller(fileToInstall.id, fileToInstall.name, fileContents)) {
		    return rollback("Failed to install file ${location}. Please notify the package developer.", false)
		}
		completedActions["fileInstalls"] << fileToInstall
        }

	atomicState.backgroundActionInProgress = false
	app.updateSetting("installBeta", false)
}

// Modify a package pathway
def prefPkgModify() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgModify"
	def pkgsToList = getInstalledPackages(true)
	return dynamicPage(name: "prefPkgModify", title: "", nextPage: "prefPkgModifyChoices", install: false, uninstall: false) {
		displayHeader(' Modify')
		section {
			paragraph "<b>Modify a Package</b>"
			paragraph "Only packages that have optional components are shown below."
			input "pkgModify", "enum", title: "Choose the package to modify", options: pkgsToList, required: true
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgModifyChoices() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgModifyChoices"
	def manifest = getInstalledManifest(pkgModify)

	def optionalApps = getOptionalAppsFromManifest(manifest)
	def optionalDrivers = getOptionalDriversFromManifest(manifest)
	def optionalBundles = getOptionalBundlesFromManifest(manifest)
	if (optionalApps?.size() > 0 || optionalDrivers?.size() > 0 || optionalBundles > 0) {
		def installedOptionalApps = []
		def installedOptionalDrivers = []
		def installedOptionalBundles = []
		for (optApp in optionalApps) {
			if (isAppInstalled(manifest, optApp.key)) {
				installedOptionalApps << optApp.key
			}
		}

		for (optDriver in optionalDrivers) {
			if (isDriverInstalled(manifest, optDriver.key)) {
				installedOptionalDrivers << optDriver.key
			}
		}

		for (optBundle in optionalBundles) {
			if (isBundleInstalled(manifest, optBundle.key)) {
				installedOptionalBundles << optBundle.key
			}
		}

		return dynamicPage(name: "prefPkgModifyChoices", title: "", nextPage: "prefVerifyPackageChanges", install: false, uninstall: false) {
			displayHeader(' Modify')
			section {
				paragraph "<b>Modify a Package</b>"
				paragraph "Items below that are checked are currently installed. Those that are not checked are currently <b>not</b> installed."
				if (optionalApps.size() > 0)
					input "appsToModify", "enum", title: "Select the apps to install/uninstall", options: optionalApps, hideWhenEmpty: true, multiple: true, defaultValue: installedOptionalApps
				if (optionalDrivers.size() > 0)
					input "driversToModify", "enum", title: "Select the drivers to install/uninstall", options: optionalDrivers, hideWhenEmpty: true, multiple: true, defaultValue: installedOptionalDrivers
			}
			section {
				paragraph "<hr>"
				input "btnMainMenu", "button", title: "Main Menu", width: 3
			}
		}
	}
	else {
		return dynamicPage(name: "prefPkgModifyChoices", title: "", install: true, uninstall: false) {
			section {
				paragraph "<b>Nothing to modify</b>"
				paragraph "This package does not have any optional components that you can modify."
			}
			section {
				paragraph "<hr>"
				input "btnMainMenu", "button", title: "Main Menu", width: 3
			}
		}
	}
}

def prefVerifyPackageChanges() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefVerifyPackageChanges"
	def appsToUninstallStr = "<ul>"
	def appsToInstallStr = "<ul>"
	def driversToUninstallStr = "<ul>"
	def driversToInstallStr = "<ul>"
	def bundlesToInstallStr = "<ul>"
	def bundlesToUninstallStr = "<ul>"
	appsToUninstallForModify = []
	appsToInstallForModify = []
	bundlesToInstallForModify = []
	driversToUninstallForModify = []
	driversToInstallForModify = []
	def hasChanges = false

	def manifest = getInstalledManifest(pkgModify)
	for (optApp in appsToModify) {
		if (!isAppInstalled(manifest,optApp)) {
			appsToInstallStr += "<li>${getAppById(manifest,optApp).name}</li>"
			appsToInstallForModify << optApp
			hasChanges = true
		}
	}
	appsToInstallStr += "</ul>"
	for (optDriver in driversToModify) {
		if (!isDriverInstalled(manifest,optDriver)) {
			driversToInstallStr += "<li>${getDriverById(manifest,optDriver).name}</li>"
			driversToInstallForModify << optDriver
			hasChanges = true
		}
	}
	driversToInstallStr += "</ul>"

	def installedApps = getInstalledOptionalApps(manifest)
	def installedDrivers = getInstalledOptionalDrivers(manifest)
	for (installedApp in installedApps) {
		if (!appsToModify?.contains(installedApp)) {
			appsToUninstallStr += "<li>${getAppById(manifest,installedApp).name}</li>"
			appsToUninstallForModify << installedApp
			hasChanges = true
		}
	}
	appsToUninstallStr += "</ul>"

	for (installedDriver in installedDrivers) {
		if (!driversToModify?.contains(installedDriver)) {
			driversToUninstallStr += "<li>${getDriverById(manifest,installedDriver).name}</li>"
			driversToUninstallForModify << installedDriver
			hasChanges = true
		}
	}
	driversToUninstallStr += "</ul>"
	for (optBundle in bundlesToModify) {
		if (!isBundleInstalled(manifest,optBundle)) {
			bundlesToInstallStr += "<li>${getBundleById(manifest,optBundle).name}</li>"
			bundlesToInstallForModify << optBundle
			hasChanges = true
		}
	}
	bundlesToInstallStr += "</ul>"

	if (hasChanges) {
		return dynamicPage(name: "prefVerifyPackageChanges", title: "", nextPage: "prefMakePackageChanges", install: false, uninstall: false) {
			displayHeader()
			section {
				paragraph "<b>Modify a Package</b>"
				paragraph "The following changes will be made. Click next when you are ready. This may take some time."
				if (appsToUninstallStr != "<ul></ul>")
					paragraph "The following apps will be uninstalled: ${appsToUninstallStr}"
				if (appsToInstallStr != "<ul></ul>")
					paragraph "The following apps will be installed: ${appsToInstallStr}"
				if (driversToUninstallStr != "<ul></ul>")
					paragraph "The following drivers will be uninstalled: ${driversToUninstallStr}"
				if (driversToInstallStr != "<ul></ul>")
					paragraph "The following drivers will be installed: ${driversToInstallStr}"
				if (bundlesToInstallStr != "<ul></ul>")
					paragraph "The following bundles will be installed: ${bundlesToInstallStr}"

				if (driversToUninstallStr != "<ul></ul>" || appsToUninstallStr != "<ul></ul>")
					paragraph "Please be sure that the apps and drivers to be uninstalled are not in use before clicking Next."
			}
			section {
				paragraph "<hr>"
				input "btnMainMenu", "button", title: "Main Menu", width: 3
			}
		}
	}
	else {
		return dynamicPage(name: "prefVerifyPackageChanges", title: "", install: true, uninstall: false) {
			displayHeader()
			section {
				paragraph "<b>Nothing to modify</b>"
				paragraph "You did not make any changes."
			}
			section {
				paragraph "<hr>"
				input "btnMainMenu", "button", title: "Main Menu", width: 3
			}
		}
	}
}

def prefMakePackageChanges() {
	if (state.mainMenu)
		return prefOptions()
	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "Executing modify"
		atomicState.backgroundActionInProgress = true
		runInMillis(1,performModify)
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefMakePackageChanges", title: "", nextPage: "prefInstall", install: false, uninstall: false, refreshInterval: 2) {
			displayHeader()
			section {
				showHideNextButton(false)
				paragraph "<b>Modifying Package</b>"
				paragraph "Your changes are currently in progress... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		return complete("Modification complete", "The package was successfully modified, click Next to return to the Main Menu.")
	}
}

def performModify() {
	if (!login())
		return triggerError("Error logging in to hub", "An error occurred logging into the hub. Please verify your Hub Security username and password.", false)

	// Download all files first to reduce the chances of a network error
	def appFiles = [:]
	def driverFiles = [:]
	def bundleFiles = [:]
	def manifest = getInstalledManifest(pkgModify)

	for (appToInstall in appsToInstallForModify) {
		def app = getAppById(manifest, appToInstall)
		def location = getItemDownloadLocation(app)
		setBackgroundStatusMessage("Downloading ${app.name}")
		def fileContents = downloadFile(location)
		if (fileContents == null) {
			return triggerError("Failed download of file", "An error occurred downloading ${location}", false)
		}
		appFiles[location] = fileContents
	}
	for (driverToInstall in driversToInstallForModify) {
		def driver = getDriverById(manifest, driverToInstall)
		def location = getItemDownloadLocation(driver)
		setBackgroundStatusMessage("Downloading ${driver.name}")
		def fileContents = downloadFile(location)
		if (fileContents == null) {
			return triggerError("Failed download of file", "An error occurred downloading ${location}", false)
		}
		driverFiles[location] = fileContents
	}

	initializeRollbackState("modify")
	for (bundleToInstall in bundlesToInstallForModify) {
		def location = getItemDownloadLocation(bundleToInstall)
		def bundleContents = bundleToInstall[location]
		setBackgroundStatusMessage("Installing ${location}")
		if (!installBundle(location)) {
			return rollback("Failed to install bundle ${location}. Please notify the package developer.", false)
		}
		else
			completedActions["bundleInstalls"] << bundleToInstall
	}

	for (appToInstall in appsToInstallForModify) {
		def app = getAppById(manifest, appToInstall)
		def location = getItemDownloadLocation(app)
		setBackgroundStatusMessage("Installing ${app.name}")
		def id = installApp(appFiles[location])
		if (id != null) {
			app.heID = id
			completedActions["appInstalls"] << id
			if (app.oauth)
				enableOAuth(app.heID)
		}
		else
			return rollback("Failed to install app ${location}. Please notify the package developer.", false)
	}
	for (appToUninstall in appsToUninstallForModify) {
		def app = getAppById(manifest, appToUninstall)
		def sourceCode = getDriverSource(app.heID)
		setBackgroundStatusMessage("Uninstalling ${app.name}")
		if (uninstallApp(app.heID)) {
			completedActions["appUninstalls"] << [id:app.id,source:sourceCode]
			app.heID = null
		}
		else
			return rollback("Failed to uninstall app ${app.name}, it may be in use. Please delete all instances of this app before uninstalling the package.", false)
	}

	for (driverToInstall in driversToInstallForModify) {
		def driver = getDriverById(manifest, driverToInstall)
		def location = getItemDownloadLocation(driver)
		setBackgroundStatusMessage("Installing ${driver.name}")
		def id = installDriver(driverFiles[location])
		if (id != null) {
			driver.heID = id
		}
		else
			return rollback("Failed to install driver ${location}. Please notify the package developer.", false)

	}
	for (driverToUninstall in driversToUninstallForModify) {
		def driver = getDriverById(manifest, driverToUninstall)
		def sourceCode = getDriverSource(driver.heID)
		setBackgroundStatusMessage("Uninstalling ${driver.name}")
		if (uninstallDriver(driver.heID)) {
			completedActions["driverUninstalls"] << [id:driver.id,source:sourceCode]
			driver.heID = null
		}
		else
			return rollback("Failed to uninstall driver ${driver.name}. Please delete all instances of this device before uninstalling the package.", false)
	}

	for (bundleToUninstall in bundlesToInstallForModify) {
		setBackgroundStatusMessage("Uninstalling ${bundleToUninstall.name}")
		if (uninstallBundle(bundleToUninstall.name)) {
			completedActions["bundleUninstalls"] << bundle
		}
		else {
			return rollback("Failed to uninstall bundle ${bundleToUninstall.name}.", false)
		}
	}

	state.manifests[pkgModify] = manifest
	minimizeStoredManifests()
	atomicState.backgroundActionInProgress = false
}

// Repair a package pathway
def prefPkgRepair() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgModify"
	def pkgsToList = getInstalledPackages(false)
	return dynamicPage(name: "prefPkgRepair", title: "", nextPage: "prefPkgRepairExecute", install: false, uninstall: false) {
		displayHeader(' Repair')
		section {
			paragraph "<b>Repair a Package</b>"
			input "pkgRepair", "enum", title: "Choose the package to repair", options: pkgsToList, required: true
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgRepairExecute() {
	if (state.mainMenu)
		return prefOptions()
	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "Executing repair"
		atomicState.backgroundActionInProgress = true
		if (pkgRepair == state.repositoryListingJSON.hpm.location)
			atomicState.hpmUpgraded = true
		else
			atomicState.hpmUpgraded = false
		runInMillis(1,performRepair)
	}
	atomicState.refreshIntervalValue = atomicState.refreshIntervalValue ? 2 : 11 	// first time refresh in 7, after refresh in 2 seconds
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefPkgRepairExecute", title: "", nextPage: "prefPkgRepairExecute", install: false, uninstall: false, refreshInterval: atomicState.refreshIntervalValue) {
			displayHeader(' Repair')
			section {
				showHideNextButton(false)
				paragraph "<b>Repairing Package</b>"
				paragraph "Your changes are currently in progress... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		atomicState.refreshIntervalValue = null
		if (!atomicState.hpmUpgraded) {
			return complete("Repair complete", "The package was successfully repaired, click Next to return to the Main Menu.")
		}
		else {
			return complete("Repair complete", "The package was successfully repaired, click Done to continue.", true)
		}
	}
}

def performRepair() {
	try {
	if (!login())
		return triggerError("Error logging in to hub", "An error occurred logging into the hub. Please verify your Hub Security username and password.", runInBackground)

	def installedApps = getAppList()
	def installedDrivers = getDriverList()

	// Download all files first to reduce the chances of a network error
	def appFiles = [:]
	def driverFiles = [:]
	def fileManagerFiles = [:]
	def bundleFiles = [:]

	def installedManifest = state.manifests[pkgRepair]
	def manifest = getJSONFile(pkgRepair)

	if (manifest) {
		def fileMgrResults = downloadFileManagerFiles(manifest)
		if (fileMgrResults.success)
			fileManagerFiles = fileMgrResults.files
		else
			return triggerError("Failed download of file", "An error occurred downloading ${fileMgrResults.name}", false)
		for (app in manifest.apps) {
			def appHeID = getAppById(installedManifest,app.id)?.heID
			if (isAppInstalled(installedManifest,app.id) && installedApps.find { it -> it.id == appHeID }) {
				setBackgroundStatusMessage("Downloading ${app.name}")
				def location = getItemDownloadLocation(app)
				def fileContents = downloadFile(location)
				if (fileContents == null) {
					return triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
				}
				appFiles[location] = fileContents
			}
			else if (app.required) {
				setBackgroundStatusMessage("Downloading ${app.name} because it is required and not installed")
				def location = getItemDownloadLocation(app)
				def fileContents = downloadFile(location)
				if (fileContents == null) {
					return triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
				}
				appFiles[location] = fileContents
			}
		}
		for (driver in manifest.drivers) {
			def driverHeID = getDriverById(installedManifest,driver.id)?.heID
			if (isDriverInstalled(installedManifest,driver.id) && installedDrivers.find { it -> it.id == driverHeID }) {
				def location = getItemDownloadLocation(driver)
				setBackgroundStatusMessage("Downloading ${driver.name}")
				def fileContents = downloadFile(location)
				if (fileContents == null) {
					return triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
				}
				driverFiles[location] = fileContents
			}
			else if (driver.required) {
				setBackgroundStatusMessage("Downloading ${driver.name} because it is required and not installed")
				def location = getItemDownloadLocation(driver)
				def fileContents = downloadFile(location)
				if (fileContents == null) {
					return triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
				}
				driverFiles[location] = fileContents
			}
		}
	}
	else {
		return triggerError("Failed download of file", "The manifest file ${pkg} no longer seems to be valid.", runInBackground)
	}

	if (manifest) {
		initializeRollbackState("update")

		manifestForRollback = installedManifest
		for (bundleToInstall in manifest.bundles) {
			def location = getItemDownloadLocation(bundleToInstall)
			bundleToInstall.beta = shouldInstallBeta(bundleToInstall) //added to fix bundle beta flag on repair.
			def bundleContents = bundleFiles[location]
			setBackgroundStatusMessage("Installing ${location}")
			if (!installBundle(location)) {
				return rollback("Failed to install bundle ${location}. Please notify the package developer.", false)
			}
			else
				completedActions["bundleInstalls"] << bundleToInstall
		}

		for (app in manifest.apps) {
			def appHeID = getAppById(installedManifest,app.id)?.heID
			if (isAppInstalled(installedManifest,app.id) && installedApps.find { it -> it.id == appHeID }) {
				app.heID = getAppById(installedManifest, app.id).heID
				app.beta = shouldInstallBeta(app)
				def location = getItemDownloadLocation(app)
				if (!enableOAuthBeforeUpgrade(app, installedApps, installedManifest))
					return rollback("Failed to enable OAuth for app ${location}.  Please notify the package developer.", runInBackground)
				def sourceCode = getAppSource(app.heID)
				setBackgroundStatusMessage("Reinstalling ${app.name}")
				if (upgradeApp(app.heID, appFiles[location])) {
					completedActions["appUpgrades"] << [heID:app.heID,source:sourceCode]
				}
				else
					return rollback("Failed to upgrade app ${location}.  Please notify the package developer.", runInBackground)
			}
			else if (app.required) {
				def location = getItemDownloadLocation(app)
				setBackgroundStatusMessage("Installing ${app.name}")
				def id = installApp(appFiles[location])
				if (id != null) {
					app.heID = id
					app.beta = shouldInstallBeta(app)
					if (app.oauth)
						enableOAuth(app.heID)
				}
				else
					return rollback("Failed to install app ${location}.  Please notify the package developer.", runInBackground)
			}
		}

		for (driver in manifest.drivers) {
			def driverHeID = getDriverById(installedManifest,driver.id)?.heID
			if (isDriverInstalled(installedManifest,driver.id) && installedDrivers.find { it -> it.id == driverHeID }) {
				def location = getItemDownloadLocation(driver)
				driver.heID = getDriverById(installedManifest, driver.id).heID
				driver.beta = shouldInstallBeta(driver)
				def sourceCode = getDriverSource(driver.heID)
				setBackgroundStatusMessage("Reinstalling ${driver.name}")
				if (upgradeDriver(driver.heID, driverFiles[location])) {
					completedActions["driverUpgrades"] << [heID:driver.heID,source:sourceCode]
				}
				else
					return rollback("Failed to upgrade driver ${location}.  Please notify the package developer.", runInBackground)
			}
			else if (driver.required) {
				def location = getItemDownloadLocation(driver)
				setBackgroundStatusMessage("Installing ${driver.name}")
				def id = installDriver(driverFiles[location])
				if (id != null) {
					driver.heID = id
					driver.beta = shouldInstallBeta(driver)
				}
				else
					return rollback("Failed to install driver ${location}.  Please notify the package developer.", runInBackground)
			}
		}

		for (fileToInstall in manifest.files) {
			def txType = fileToInstall.transferType
			def location = getItemDownloadLocation(fileToInstall)
			def fileContents = fileManagerFiles[location]
			setBackgroundStatusMessage("Installing ${location}")

			def fileInstaller = (txType == "binary") ? this.&installFileBinary : this.&installFile
			if (!fileInstaller(fileToInstall.id, fileToInstall.name, fileContents)) {
			    return rollback("Failed to install file ${location}. Please notify the package developer.", false)
			}
			completedActions["fileInstalls"] << fileToInstall

		}

		if (state.manifests[pkgRepair] != null)
			copyInstalledItemsToNewManifest(state.manifests[pkgRepair], manifest)
		state.manifests[pkgRepair] = manifest
		minimizeStoredManifests()
	}
	else {
	}

	logDebug "Repair complete"
	if (runInBackground == true)
		return true
	}
	finally {
		atomicState.backgroundActionInProgress = false
	}
}

// Uninstall a package pathway
def prefPkgUninstall() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgUninstall"
	def pkgsToList = getInstalledPackages(false)

	return dynamicPage(name: "prefPkgUninstall", title: "", nextPage: "prefPkgUninstallConfirm", install: false, uninstall: false) {
		displayHeader(' UnInstall')
		section {
			paragraph "<b>Uninstall Packages</b>"
			input "pkgUninstall", "enum", title: "Choose the package(s) to uninstall", options: pkgsToList, required: true, multiple: true
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgUninstallConfirm() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgUninstallConfirm"
	return dynamicPage(name: "prefPkgUninstallConfirm", title: "", nextPage: "prefUninstall", install: false, uninstall: false) {
		displayHeader(' UnInstall')
		section {
			paragraph "<b>Uninstall Packages</b>"
			paragraph "The following apps and drivers will be removed:"

			def str = "<ul>"
			for (pkgToUninstall in pkgUninstall) {
				def pkg = state.manifests[pkgToUninstall]
				for (app in pkg.apps) {
					if (app.heID != null)
						str += "<li>${app.name} (App)</li>"
				}

				for (driver in pkg.drivers) {
					if (driver.heID != null)
						str += "<li>${driver.name} (Device Driver)</li>"
				}

				for (bundle in pkg.bundles) {
					if (bundle.name != null)
						str += "<li>${bundle.name} (Bundle)</li>"
				}
			}
			str += "</ul>"
			paragraph str
			paragraph "Please be sure that the app and device drivers are not in use, then click Next to continue."
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefUninstall() {
	if (state.mainMenu)
		return prefOptions()
	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "Performing uninstall"
		atomicState.backgroundActionInProgress = true
		runInMillis(1,performUninstall)
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefUninstall", title: "", nextPage: "prefUninstall", install: false, uninstall: false, refreshInterval: 2) {
			displayHeader(' UnInstall')
			section {
				showHideNextButton(false)
				paragraph "<b>Uninstall in progress</b>"
				paragraph "Your uninstall is currently in progress... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		return complete("Uninstall complete", "The package was successfully uninstalled, click Next to return to the Main Menu.")
	}
}

def performUninstall() {
	if (!login())
		return triggerError("Error logging in to hub", "An error occurred logging into the hub. Please verify your Hub Security username and password.", false)

	if (location.hub.firmwareVersionString >= "2.3.6.126") {
		def preflight = getUninstallPreflight()
		if (preflight.errors) {
			def details = preflight.errors.collect { "&bull; ${it}" }.join("<br>")
			return triggerError("Unable to Verify Package Usage", "The uninstall was not started because HPM could not verify whether all selected apps and drivers are unused.<br><br>${details}", false)
		}
		if (preflight.blockers) {
			def details = preflight.blockers.collect { blocker ->
				def usage = blocker.type == "App" ? "app instance" : "device"
				def usageCount = blocker.count == 1 ? usage : "${usage}s"
				return "&bull; ${blocker.packageName}: ${blocker.name} (${blocker.type}, used by ${blocker.count} ${usageCount})"
			}.join("<br>")
			return triggerError("Package In Use", "The uninstall was not started. Remove the following app instances or devices, then try again.<br><br>${details}", false)
		}
	}

	for (pkgToUninstall in pkgUninstall) {
		def pkg = state.manifests[pkgToUninstall]
		manifestForRollback = pkg

		initializeRollbackState("uninstall")

		for (app in pkg.apps) {
			if (app.heID != null) {
				def sourceCode = getAppSource(app.heID)
				setBackgroundStatusMessage("Uninstalling ${app.name}")
				if (uninstallApp(app.heID)) {
					completedActions["appUninstalls"] << [id:app.id,source:sourceCode]
				}
				else
					return rollback("Failed to uninstall app ${app.location}, it may be in use. Please delete all instances of this app before uninstalling the package.", false)
			}
		}

		for (driver in pkg.drivers) {
			if (driver.heID != null) {
				def sourceCode = getDriverSource(driver.heID)
				setBackgroundStatusMessage("Uninstalling ${driver.name}")
				if (uninstallDriver(driver.heID)) {
					completedActions["driverUninstalls"] << [id:driver.id,source:sourceCode]
				}
				else
					return rollback("Failed to uninstall driver ${driver.location}. Please delete all instances of this device before uninstalling the package.", false)
			}

		}

		for (file in pkg.files) {
			setBackgroundStatusMessage("Uninstalling ${file.name}")
			if (uninstallFile(file.id, file.name)) {
				completedActions["fileUninstalls"] << file
			}
			else {
				return rollback("Failed to uninstall file ${file.name}.", false)
			}
		}

		for (bundle in pkg.bundles) {
			setBackgroundStatusMessage("Uninstalling ${bundle.name}")
			if (uninstallBundle(bundle.name)) {
				completedActions["bundleUninstalls"] << bundle
			}
			else {
				return rollback("Failed to uninstall bundle ${bundle.name}.", false)
			}
		}

		if (pkgBetaOn) {
			app.updateSetting("pkgBetaOn", pkgBetaOn.minus(pkg.packageName))
			if (pkgBetaOn.isEmpty()) app.updateSetting("includeBetas", false)
		}

		state.manifests.remove(pkgToUninstall)
	}

	atomicState.backgroundActionInProgress = false
}

def getUninstallPreflight() {
	def appsToCheck = []
	def driversToCheck = []
	def errors = []

	for (pkgToUninstall in pkgUninstall) {
		def pkg = state.manifests[pkgToUninstall]
		if (pkg == null) {
			errors << "The selected package ${pkgToUninstall} is no longer installed."
			continue
		}
		for (app in (pkg.apps ?: [])) {
			if (app.heID != null)
				appsToCheck << [packageName:pkg.packageName, item:app]
		}
		for (driver in (pkg.drivers ?: [])) {
			if (driver.heID != null)
				driversToCheck << [packageName:pkg.packageName, item:driver]
		}
	}

	def installedApps = appsToCheck ? getAppList() : []
	def installedDrivers = driversToCheck ? getDriverList() : []
	def blockers = []

	for (appToCheck in appsToCheck) {
		def installedApp = installedApps.find { it.id == appToCheck.item.heID.toString() }
		if (installedApp == null || !(installedApp.usedBy instanceof List))
			errors << "Usage information was not available for app ${appToCheck.item.name} in ${appToCheck.packageName}."
		else if (!installedApp.usedBy.isEmpty())
			blockers << [packageName:appToCheck.packageName, name:appToCheck.item.name, type:"App", count:installedApp.usedBy.size()]
	}

	for (driverToCheck in driversToCheck) {
		def installedDriver = installedDrivers.find { it.id == driverToCheck.item.heID.toString() }
		if (installedDriver == null || !(installedDriver.usedBy instanceof List))
			errors << "Usage information was not available for driver ${driverToCheck.item.name} in ${driverToCheck.packageName}."
		else if (!installedDriver.usedBy.isEmpty())
			blockers << [packageName:driverToCheck.packageName, name:driverToCheck.item.name, type:"Driver", count:installedDriver.usedBy.size()]
	}

	return [blockers:blockers, errors:errors]
}

def addUpdateDetails(pkgId, pkgName, releaseNotes, updateType, item, forceProduction = false) {
	if (updateDetails[pkgId] == null)
		updateDetails[pkgId] = [name: null, releaseNotes: null, items: [], forceProduction: null]
	if (pkgName != null)
		updateDetails[pkgId].name = pkgName
	if (releaseNotes != null)
		updateDetails[pkgId].releaseNotes = releaseNotes
	updateDetails[pkgId].items << [type: updateType,  id: item?.id, name: item?.name, forceProduction: forceProduction]

}

// Update packages pathway
def performUpdateCheck() {
	packagesWithUpdates = [:]

	for (pkg in state.manifests) {
		try {
			setBackgroundStatusMessage("Checking for updates for ${state.manifests[pkg.key].packageName}")
			def manifest = getJSONFile(pkg.key)
			if (shouldInstallBeta(manifest)) {
				manifest = getJSONFile(getItemDownloadLocation(manifest))
				if (manifest)
					manifest.beta = true
				else {
					manifest = getJSONFile(pkg.key)
					manifest.beta = false
				}
			}
			else
				manifest.beta = false

			if (manifest == null) {
				log.warn "Found a bad manifest ${pkg.key}, please notify the package developer."
				continue
			}

			if (manifest.minimumHEVersion != null && !verifyHEVersion(manifest.minimumHEVersion)) {
				log.warn "New version of ${manifest.packageName} found but requires ${manifest.minimumHEVersion}, please update your firmware to upgrade."
				continue
			}
			def betaSelected = false
				if (includeBetas) {
				betaSelected = pkgBetaOn?.contains(state.manifests[pkg.key].packageName)
			}

			def newVersionResult = newVersionAvailable(manifest, state.manifests[pkg.key], betaSelected)
			if (newVersionResult.newVersion) {
				def version = betaSelected && manifest.betaVersion != null ? manifest.betaVersion : manifest.version
				packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (installed: ${state.manifests[pkg.key].version ?: "N/A"} current: ${version})"]
				setBackgroundStatusMessage("Updates found for package ${pkg.key}")

				def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
				addUpdateDetails(pkg.key, manifest.packageName, notes, "package", null, newVersionResult.forceProduction)
			}
			else {
				def appOrDriverNeedsUpdate = false
				for (app in manifest.apps) {
					try {
						if (app.id) {  // skip if an app is not actually defined
							def installedApp = getAppById(state.manifests[pkg.key], app.id)
							if (app?.version != null && installedApp?.version != null) {
								newVersionResult = newVersionAvailable(app, installedApp, betaSelected)
								if (newVersionResult.newVersion) {
									if (!appOrDriverNeedsUpdate) { // Only add a package to the list once
										packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (driver or app has a new version)"]
									}
									appOrDriverNeedsUpdate = true
									def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                              				addUpdateDetails(pkg.key, manifest.packageName, notes, "specificapp", app, newVersionResult.forceProduction)
								}
							}
							else if ((!installedApp || (!installedApp.required && installedApp.heID == null)) && app.required) {
								if (!appOrDriverNeedsUpdate) { // Only add a package to the list once
									packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (driver or app has a new requirement)"]
								}
								appOrDriverNeedsUpdate = true
                  					def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                  					addUpdateDetails(pkg.key, manifest.packageName, notes, "reqapp", app, newVersionResult.forceProduction)
							}
							else if (!installedApp && !app.required) {
								if (!appOrDriverNeedsUpdate) { // Only add a package to the list once
									packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (new optional app or driver is available)"]
								}
								appOrDriverNeedsUpdate = true
								def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                        				addUpdateDetails(pkg.key, manifest.packageName, notes, "optapp", app, newVersionResult.forceProduction)
							}
						}
					}
					catch (any) {
						logInfo "Skipping a bad app manifest ${state.manifests[pkg.key].packageName}. Please notify the package developer."
					}
				}
				for (driver in manifest.drivers) {
					try {
						if (driver.id) {  // skip if a driver is not actually defined
							def installedDriver = getDriverById(state.manifests[pkg.key], driver.id)
							if (driver?.version != null && installedDriver?.version != null) {
								newVersionResult = newVersionAvailable(driver, installedDriver, betaSelected)
								if (newVersionResult.newVersion) {
									if (!appOrDriverNeedsUpdate) {// Only add a package to the list once
										packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (driver or app has a new version)"]
									}
									appOrDriverNeedsUpdate = true
                        					def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                        					addUpdateDetails(pkg.key, manifest.packageName, notes, "specificdriver", driver, newVersionResult.forceProduction)
								}
							}
							else if ((!installedDriver || (!installedDriver.required && installedDriver.heID == null)) && driver.required) {
								if (!appOrDriverNeedsUpdate) { // Only add a package to the list once
									packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (driver or app has a new requirement)"]
								}
								appOrDriverNeedsUpdate = true
                        				def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                        				addUpdateDetails(pkg.key, manifest.packageName, notes, "reqdriver", driver, newVersionResult.forceProduction)
							}
							else if (!installedDriver && !driver.required) {
                        				def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                        				addUpdateDetails(pkg.key, manifest.packageName, notes, "optdriver", driver, newVersionResult.forceProduction)
								if (!appOrDriverNeedsUpdate) { // Only add a package to the list once
									packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (new optional app or driver is available)"]
								}
								appOrDriverNeedsUpdate = true
							}
						}
					}
					catch (e) {
						logInfo "Skipping a bad driver manifest ${state.manifests[pkg.key].packageName}. ${e} Please notify the package developer."
					}
				}
				for (bundle in manifest.bundles) {
				    try {
				        if (bundle.id) { // skip if a bundle is not actually defined
				            def installedBundle = getBundleById(state.manifests[pkg.key], bundle.id)
				            if (bundle?.version != null && installedBundle?.version != null) {
							newVersionResult = newVersionAvailable(bundle, installedBundle, betaSelected)
							if (newVersionResult.newVersion) {
								if (!appOrDriverNeedsUpdate) {// Only add a package to the list once
									packagesWithUpdates << ["${pkg.key}": "${state.manifests[pkg.key].packageName} (driver or app has a new version)"]
								}
								appOrDriverNeedsUpdate = true
                        				def notes = (betaSelected && manifest.betaReleaseNotes) ? manifest.betaReleaseNotes : manifest.releaseNotes
                        				addUpdateDetails(pkg.key, manifest.packageName, notes, "bundle", bundle, newVersionResult.forceProduction)
							}
						} 
				        }
				    }
				    catch (e) {
						logInfo "Skipping a bad bundle manifest ${state.manifests[pkg.key].packageName}. ${e} Please notify the package developer."
				    }
				}
			}
		}
		catch (e) {
			logInfo "Skipping a bad package manifest ${state.manifests[pkg.key].packageName}. ${e} Please notify the package developer."
		}
	}
	packagesWithUpdates = packagesWithUpdates.sort { it -> it.value }
	atomicState.backgroundActionInProgress = false
	return packagesWithUpdates
}

def prefPkgUpdate() {
	if (state.mainMenu)
		return prefOptions()
	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "Update chosen"
		state.updatesNotified = false
		updateDetails = [:]
		optionalItemsToShow = [:]
		atomicState.backgroundActionInProgress = true
		runInMillis(1,performUpdateCheck)
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefPkgUpdate", title: "", nextPage: "prefPkgUpdate", install: false, uninstall: false, refreshInterval: 2) {
			displayHeader(' Update')
			section {
				paragraph "<b>Checking for updates</b>"
				paragraph "Checking for updates... Please wait..."
				paragraph getBackgroundStatusMessage()
				showHideNextButton(false)
			}
		}
	}
	else if (atomicState.backgroundActionInProgress == false) {
		if (packagesWithUpdates.size() > 0) {
			logDebug "Updates available"
			app.updateLabel("Hubitat Package Manager <span style='color:green'>Updates Available</span>")
			return dynamicPage(name: "prefPkgUpdate", title: "", nextPage: "prefPkgVerifyUpdates", install: false, uninstall: false) {
				displayHeader(' Update')
				section {
					paragraph "<b>Updates Available</b>"
					paragraph "Updates are available."
					input "pkgsToUpdate", "enum", title: "Which packages do you want to update?", multiple: true, required: true, options:packagesWithUpdates, submitOnChange: true

				}

				if (updateDetails?.size() > 0 && pkgsToUpdate != null) {
					for (pkgToUpdate in pkgsToUpdate) {
						def updateDetailsForPkg = updateDetails[pkgToUpdate]
						for (details in updateDetailsForPkg.items) {
							if (details.type == "optapp" || details.type == "optdriver") {
								optionalItemsToShow["${pkgToUpdate}~${details.id}"] = "${details.name} (${updateDetailsForPkg.name})"
							}
						}
					}
					if (optionalItemsToShow?.size() > 0) {
						section {
							input "pkgsToAddOpt", "enum", title: "One or more packages has new optional components. Choose which ones to add", multiple: true, options:optionalItemsToShow
						}
					}

				}
				section {
					if (updateDetails?.size() > 0 && pkgsToUpdate != null)
						showHideNextButton(true)
					else
						showHideNextButton(false)
				}
				section {
					paragraph "<hr>"
					input "btnMainMenu", "button", title: "Main Menu", width: 3
				}
			}
		}
		else {
			logDebug "No updates available"
			app.updateLabel("Hubitat Package Manager")
			return complete("No Updates Available", "All packages are up to date, click Next to return to the Main Menu.")
		}
	}
}

def prefPkgVerifyUpdates() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgVerifyUpdates"
	statusMessage = ""
	atomicState.backgroundActionInProgress = null
	errorOccurred = null
	errorTitle = null
	errorMessage = null

	def updatesToInstall = "<ul>"

	if (pkgsToUpdate.size() == packagesWithUpdates.size())
		app.updateLabel("Hubitat Package Manager")
	else
		app.updateLabel("Hubitat Package Manager <span style='color:green'>Updates Available</span>")

	for (pkg in pkgsToUpdate) {
		updatesToInstall += "<li>${state.manifests[pkg].packageName}"

		def notes = (updateDetails[pkg].betaReleaseNotes) ? updateDetails[pkg].betaReleaseNotes : updateDetails[pkg].releaseNotes
		if (notes) {
			updatesToInstall += "<br>"
			updatesToInstall += "<textarea rows=6 class='mdl-textfield' readonly='true'>$notes</textarea>"	
			updatesToInstall += "</li>"
		}
	}

	updatesToInstall += "</ul>"
	def optStrToInstall = "<ul>"
	for (optItem in pkgsToAddOpt) {
		optStrToInstall += "<li>${optionalItemsToShow[optItem]}</li>"
	}
	optStrToInstall += "</ul>"

	return dynamicPage(name: "prefPkgVerifyUpdates", title: "", nextPage: "prefPkgUpdatesComplete", install: false, uninstall: false) {
		displayHeader(' Update')
		section {
			paragraph "<b>Install Updates?</b>"
			paragraph "The following updates will be installed: ${updatesToInstall}"
			if (optStrToInstall != "<ul></ul>")
				paragraph "The following optional items will be added: ${optStrToInstall}"
			paragraph "Click Next to continue. This may take some time."
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgUpdatesComplete() {
	if (state.mainMenu)
		return prefOptions()

	if (errorOccurred == true) {
		return buildErrorPage(errorTitle, errorMessage)
	}
	if (atomicState.backgroundActionInProgress == null) {
		logDebug "Performing update"
		atomicState.hpmUpgraded = false
		for (pkg in pkgsToUpdate) {
			if (pkg == state.repositoryListingJSON.hpm.location) {
				atomicState.hpmUpgraded = true
				break
			}
		}
		atomicState.backgroundActionInProgress = true
		runInMillis(1,performUpdates)
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefPkgUpdatesComplete", title: "", nextPage: "prefPkgUpdatesComplete", install: false, uninstall: false, refreshInterval: 2) {
			displayHeader(' Update')
			section {
				showHideNextButton(false)
				paragraph "<b>Installing Updates</b>"
				paragraph "Installing updates... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		if (!atomicState.hpmUpgraded)
			return complete("Updates complete", "The updates have been installed, click Next to return to the Main Menu.")
		else {
			return complete("Updates complete", "The updates have been installed, click Done to continue.", true)
		}
	}
}

def shouldUpgrade(pkg, id) {
	def pkgUpdateDetails = updateDetails[pkg]

	for (updateItem in pkgUpdateDetails.items) {
		if (updateItem.type == "package")
			return true
		else if ((updateItem.type == "specificapp" || updateItem.type == "specificdriver") && updateItem.id == id)
			return true
	}
	return false
}

def optionalItemsOnly(pkg) {
	def pkgUpdateDetails = updateDetails[pkg]
	for (updateItem in pkgUpdateDetails.items) {
		if (updateItem.type == "package" || updateItem.type == "specificapp" || updateItem.type == "specificdriver" || updateItem.type == "reqapp" || updateItem.type == "reqdriver")
			return false
	}
	return true
}

def forceProduction(pkg, id) {
	def pkgUpdateDetails = updateDetails[pkg]

	for (updateItem in pkgUpdateDetails.items) {
		if (updateItem.type == "package")
			return updateItem.forceProduction
		else if ((updateItem.type == "specificapp" || updateItem.type == "specificdriver") && updateItem.id == id)
			return updateItem.forceProduction
	}
	return false
}

def performUpdates(runInBackground) {
	def resultData = [success: null, succeeded: [], failed: [], message: null, selfUpdatePending: false]
	def hpmPackageLocation = state.repositoryListingJSON.hpm?.location
	def hpmSelfUpdateRequested = hpmPackageLocation != null && pkgsToUpdate?.contains(hpmPackageLocation)
	def packagesToUpdateNow = (pkgsToUpdate ?: []).findAll { it != hpmPackageLocation }
	if (packagesToUpdateNow.size() > 0 && !login()) {
		resultData.message = triggerError("Error logging in to hub", "An error occurred logging into the hub. Please verify your Hub Security username and password.", runInBackground)
		resultData.success = false
		return resultData
	}

	// Download all files first to reduce the chances of a network error
	def downloadedManifests = [:]
	def appFiles = [:]
	def driverFiles = [:]
	def fileManagerFiles = [:]

	for (pkg in packagesToUpdateNow) {
		def manifest = getJSONFile(pkg)

		if (shouldInstallBeta(manifest)) {
			manifest = getJSONFile(getItemDownloadLocation(manifest))
			if (manifest)
				manifest.beta = true
			else
				manifest = getJSONFile(pkg)
		}
		else
			manifest.beta = false
		def installedManifest = state.manifests[pkg]

		downloadedManifests[pkg] = manifest
		if (manifest) {
			def fileMgrResults = downloadFileManagerFiles(manifest)
			if (fileMgrResults.success)
				fileManagerFiles = fileManagerFiles + fileMgrResults.files
			else
				return triggerError("Failed download of file", "An error occurred downloading ${fileMgrResults.name}", false)
			for (app in manifest.apps) {
				if (isAppInstalled(installedManifest,app.id)) {
					if (shouldUpgrade(pkg, app.id)) {
						def location
						if (!forceProduction(pkg, app.id))
							location = getItemDownloadLocation(app)
						else
							location = app.location
						setBackgroundStatusMessage("Downloading ${app.name}")
						def fileContents = downloadFile(location)
						if (fileContents == null) {
							resultData.success = false
							resultData.failed << pkg
							resultData.message = triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
							return resultData
						}
						appFiles[location] = fileContents
					}
				}
				else if (app.required && !optionalItemsOnly(pkg)) {
					def location
					if (!forceProduction(pkg, app.id))
						location = getItemDownloadLocation(app)
					else
						location = app.location
					setBackgroundStatusMessage("Downloading ${app.name} because it is required and not installed")
					def fileContents = downloadFile(location)
					if (fileContents == null) {
						resultData.success = false
						resultData.failed << pkg
						resultData.message = triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
						return resultData
					}
					appFiles[location] = fileContents
				}
				else {
					def location
					if (!forceProduction(pkg, app.id))
						location = getItemDownloadLocation(app)
					else
						location = app.location
					for (optItem in pkgsToAddOpt) {
						def splitParts = optItem.split('~')
						if (splitParts[0] == pkg) {
							if (splitParts[1] == app.id) {
								setBackgroundStatusMessage("Downloading optional component ${app.name}")
								def fileContents = downloadFile(location)
								if (fileContents == null) {
									resultData.success = false
									resultData.failed << pkg
									resultData.message = triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
									return resultData
								}
								appFiles[location] = fileContents
							}
						}
					}
				}
			}
			for (driver in manifest.drivers) {
				if (isDriverInstalled(installedManifest,driver.id)) {
					if (shouldUpgrade(pkg, driver.id)) {
						def location
						if (!forceProduction(pkg, driver.id))
							location = getItemDownloadLocation(driver)
						else
							location = driver.location
						setBackgroundStatusMessage("Downloading ${driver.name}")
						def fileContents = downloadFile(location)
						if (fileContents == null) {
							resultData.success = false
							resultData.failed << pkg
							resultData.message = triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
							return resultData
						}
						driverFiles[location] = fileContents
					}
				}
				else if (driver.required && !optionalItemsOnly(pkg)) {
					def location
					if (!forceProduction(pkg, driver.id))
						location = getItemDownloadLocation(driver)
					else
						location = driver.location
					setBackgroundStatusMessage("Downloading ${driver.name} because it is required and not installed")
					def fileContents = downloadFile(location)
					if (fileContents == null) {
						resultData.success = false
						resultData.failed << pkg
						resultData.message = triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
						return resultData
					}
					driverFiles[location] = fileContents
				}
				else {
					def location
					if (!forceProduction(pkg, driver.id))
						location = getItemDownloadLocation(driver)
					else
						location = driver.location
					for (optItem in pkgsToAddOpt) {
						def splitParts = optItem.split('~')
						if (splitParts[0] == pkg && splitParts[1] == driver.id) {
							setBackgroundStatusMessage("Downloading optional component ${driver.name}")
							def fileContents = downloadFile(location)
							if (fileContents == null) {
								resultData.success = false
								resultData.failed << pkg
								resultData.message = triggerError("Failed download of file", "An error occurred downloading ${location}", runInBackground)
								return resultData
							}
							driverFiles[location] = fileContents
						}
					}
				}
			}
		}
		else {
			resultData.success = false
			resultData.failed << pkg
			resultData.message = triggerError("Failed download of file", "The manifest file ${pkg} no longer seems to be valid.", runInBackground)
			return resultData
		}
	}

	def downloadedFileCount = appFiles.size() + driverFiles.size()
	def downloadedFileNoun = downloadedFileCount == 1 ? "file" : "files"
	def downloadedBytes = (appFiles.values()*.length().sum() ?: 0) + (driverFiles.values()*.length().sum() ?: 0)
	if (hpmSelfUpdateRequested) {
		logDebug "Downloaded ${downloadedFileCount} additional non-HPM source ${downloadedFileNoun} totalling ${downloadedBytes} chars; HPM will download separately"
	}
	else {
		logDebug "Downloaded ${downloadedFileCount} new source ${downloadedFileNoun} totalling ${downloadedBytes} chars before starting upgrades"
	}

	def rollbackBytesHeld = 0
	for (pkg in packagesToUpdateNow) {
		def manifest = downloadedManifests[pkg]
		def installedManifest = state.manifests[pkg]

		if (manifest) {
			initializeRollbackState("update")

			manifestForRollback = manifest
			if (manifest.betaVersion && includeBetas)
				manifest.beta = true

			for (bundle in manifest.bundles) {
				def location = getItemDownloadLocation(bundle)
				setBackgroundStatusMessage("Installing ${location}")
				bundle.beta = shouldInstallBeta(bundle) && !forceProduction(pkg, bundle.id)
				if (!installBundle(location)) {
					return rollback("Failed to install bundle ${location}. Please notify the package developer.", false)
				}
				else
					completedActions["bundleInstalls"] << bundle
			}

			// installBundle can re-register the apps/drivers packaged inside the bundle under new
			// heIDs, so the list must be refreshed after bundle installs, not before them.
			def currentAppList = getAppList()
			def currentDriverList = getDriverList()

			for (app in manifest.apps) {
				if (isAppInstalled(installedManifest,app.id)) {
					if (shouldUpgrade(pkg, app.id)) {
						def location
						if (!forceProduction(pkg, app.id))
							location = getItemDownloadLocation(app)
						else
							location = app.location
						def upgradeSucceeded = false
						try {
							app.heID = getAppById(installedManifest, app.id).heID
							def resolvedHeID = resolveCurrentHeID(currentAppList, app.heID, app.name)
							if (resolvedHeID != app.heID) {
								getAppById(installedManifest, app.id).heID = resolvedHeID
								app.heID = resolvedHeID
							}
							if (app.heID == null) {
								// no longer exists on the hub under any ID - nothing to upgrade
								upgradeSucceeded = true
							}
							else {
								app.beta = shouldInstallBeta(app) && !forceProduction(pkg, app.id)
								if (enableOAuthBeforeUpgrade(app, currentAppList, installedManifest)) {
									def sourceCode = getAppSource(app.heID)
									setBackgroundStatusMessage("Upgrading ${app.name}")
									rollbackBytesHeld += (sourceCode?.length() ?: 0)
									logDebug "Rollback buffer holding ${rollbackBytesHeld} chars across ${completedActions['appUpgrades'].size() + completedActions['driverUpgrades'].size() + 1} items before upgrading ${app.name}"
									if (upgradeApp(app.heID, appFiles[location])) {
										completedActions["appUpgrades"] << [heID:app.heID,source:sourceCode]
										upgradeSucceeded = true
									}
								}
							}
						}
						catch (e) {
							// catches anything escaping getAppById/getAppSource/upgradeApp so a failure
							// here is never silent - previously this could roll back with zero diagnostic info.
							try { log.error "Unexpected error upgrading app ${app.name} (heID ${app.heID}): ${describeHttpError(e)}" } catch (ignored) {}
							recordLastUpgradeError("Unexpected error upgrading app ${app.name} (heID ${app.heID}): ${describeHttpError(e)}")
						}
						if (!upgradeSucceeded) {
							resultData.success = false
							resultData.failed << pkg
							resultData.message = rollback("Failed to upgrade app ${location}", runInBackground)
							return resultData
						}
					}
				}
				else if (app.required && !optionalItemsOnly(pkg)) {
					def location
					if (!forceProduction(pkg, app.id))
						location = getItemDownloadLocation(app)
					else
						location = app.location
					setBackgroundStatusMessage("Installing ${app.name}")
					def id = installApp(appFiles[location])
					if (id != null) {
						app.heID = id
						app.beta = shouldInstallBeta(app) && !forceProduction(pkg, app.id)
						if (app.oauth)
							enableOAuth(app.heID)
					}
					else {
						resultData.success = false
						resultData.failed << pkg
						resultData.message = rollback("Failed to install app ${location}", runInBackground)
						return resultData
					}
				}
				else {
					def location
					if (!forceProduction(pkg, app.id))
						location = getItemDownloadLocation(app)
					else
						location = app.location
					for (optItem in pkgsToAddOpt) {
						def splitParts = optItem.split('~')
						if (splitParts[0] == pkg) {
							if (splitParts[1] == app.id) {
								setBackgroundStatusMessage("Installing ${app.name}")
								def id = installApp(appFiles[location])
								if (id != null) {
									app.heID = id
									app.beta = shouldInstallBeta(app) && !forceProduction(pkg, app.id)
									if (app.oauth)
										enableOAuth(app.heID)
								}
								else {
									resultData.success = false
									resultData.failed << pkg
									resultData.message = rollback("Failed to install app ${location}", runInBackground)
									return resultData
								}
							}
						}
					}
				}
			}

			for (driver in manifest.drivers) {
				if (isDriverInstalled(installedManifest,driver.id)) {
					if (shouldUpgrade(pkg, driver.id)) {
						def location
						if (!forceProduction(pkg, driver.id))
							location = getItemDownloadLocation(driver)
						else
							location = driver.location
						def upgradeSucceeded = false
						try {
							driver.heID = getDriverById(installedManifest, driver.id).heID
							def resolvedHeID = resolveCurrentHeID(currentDriverList, driver.heID, driver.name)
							if (resolvedHeID != driver.heID) {
								getDriverById(installedManifest, driver.id).heID = resolvedHeID
								driver.heID = resolvedHeID
							}
							if (driver.heID == null) {
								// no longer exists on the hub under any ID - nothing to upgrade
								upgradeSucceeded = true
							}
							else {
								driver.beta = shouldInstallBeta(driver) && !forceProduction(pkg, driver.id)
								def sourceCode = getDriverSource(driver.heID)
								setBackgroundStatusMessage("Upgrading ${driver.name}")
								rollbackBytesHeld += (sourceCode?.length() ?: 0)
								logDebug "Rollback buffer holding ${rollbackBytesHeld} chars across ${completedActions['appUpgrades'].size() + completedActions['driverUpgrades'].size() + 1} items before upgrading ${driver.name}"
								if (upgradeDriver(driver.heID, driverFiles[location])) {
									completedActions["driverUpgrades"] << [heID:driver.heID,source:sourceCode]
									upgradeSucceeded = true
								}
							}
						}
						catch (e) {
							// catches anything escaping getDriverById/getDriverSource/upgradeDriver so a failure
							// here is never silent - previously this could roll back with zero diagnostic info.
							try { log.error "Unexpected error upgrading driver ${driver.name} (heID ${driver.heID}): ${describeHttpError(e)}" } catch (ignored) {}
							recordLastUpgradeError("Unexpected error upgrading driver ${driver.name} (heID ${driver.heID}): ${describeHttpError(e)}")
						}
						if (!upgradeSucceeded) {
							resultData.success = false
							resultData.failed << pkg
							resultData.message = rollback("Failed to upgrade driver ${location}", runInBackground)
							return resultData
						}
					}
				}
				else if (driver.required && !optionalItemsOnly(pkg)) {
					def location
					if (!forceProduction(pkg, driver.id))
						location = getItemDownloadLocation(driver)
					else
						location = driver.location
					setBackgroundStatusMessage("Installing ${driver.name}")
					def id = installDriver(driverFiles[location])
					if (id != null) {
						driver.heID = id
						driver.beta = shouldInstallBeta(driver) && !forceProduction(pkg, driver.id)
					}
					else {
						resultData.success = false
						resultData.failed << pkg
						resultData.message = rollback("Failed to install driver ${location}", runInBackground)
						return resultData
					}
				}
				else {
					def location
					if (!forceProduction(pkg, driver.id))
						location = getItemDownloadLocation(driver)
					else
						location = driver.location
					for (optItem in pkgsToAddOpt) {
						def splitParts = optItem.split('~')
						if (splitParts[0] == pkg) {
							if (splitParts[1] == driver.id) {
								setBackgroundStatusMessage("Installing ${driver.name}")
								def id = installDriver(driverFiles[location])
								if (id != null) {
									driver.heID = id
									driver.beta = shouldInstallBeta(driver) && !forceProduction(pkg, driver.id)
								}
								else {
									resultData.success = false
									resultData.failed << pkg
									resultData.message = rollback("Failed to install driver ${location}", runInBackground)
									return resultData
								}
							}
						}
					}
				}
			}

			for (fileToInstall in manifest.files) {
				def txType = fileToInstall.transferType
				def location = getItemDownloadLocation(fileToInstall)
				def fileContents = fileManagerFiles[location]
				setBackgroundStatusMessage("Installing ${location}")

				def fileInstaller = (txType == "binary") ? this.&installFileBinary : this.&installFile
				if (!fileInstaller(fileToInstall.id, fileToInstall.name, fileContents)) {
				    return rollback("Failed to install file ${location}. Please notify the package developer.", false)
				}
				completedActions["fileInstalls"] << fileToInstall
			}

			if (state.manifests[pkg] != null)
				copyInstalledItemsToNewManifest(state.manifests[pkg], manifest)
			resultData.succeeded << pkg
			state.manifests[pkg] = manifest
			minimizeStoredManifests()
		}
		else {
		}
	}
	if (hpmSelfUpdateRequested) {
		atomicState.pendingHpmSelfUpdate = [
			packageLocation: hpmPackageLocation,
			runInBackground: runInBackground == true
		]
		setBackgroundStatusMessage("Scheduling Hubitat Package Manager self-update")
		if (runInBackground == true) {
			resultData.success = true
			resultData.selfUpdatePending = true
			return resultData
		}
		runInMillis(1000, "performHpmSelfUpdate", [overwrite: true])
		logDebug "HPM self-update scheduled; ending the current update invocation"
		return
	}

	state.updatesNotified = false
	logDebug "Updates complete"
	if (runInBackground != true)
		atomicState.backgroundActionInProgress = false
	else {
		resultData.success = true
		return resultData
	}
}

def prefPkgMatchUp() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgMatchUp"

	return dynamicPage(name: "prefPkgMatchUp", title: "", nextPage: "prefPkgMatchUpVerify", install: false, uninstall: false) {
		displayHeader(' MatchUp')
		section {
			paragraph "<b>Match Installed Apps and Drivers</b>"
			paragraph "This will go through all of the apps and drivers you currently have installed in Hubitat and attempt to find matching packages. This process can take minutes or even hours depending on how many apps and drivers you have installed. Click Next to continue."
			paragraph "<b>Match Up Method - Fast or Local</b>"
			input "matchMethod", "bool", title: "Fast Match", defaultValue: true, submitOnChange: true
		}
		if (!state.firstRun) {
			section {
				paragraph "<hr>"
				input "btnMainMenu", "button", title: "Main Menu", width: 3
			}
		}
	}
}

def prefPkgMatchUpVerify() {
	if (state.mainMenu) { return prefOptions() }
	if (errorOccurred == true) { return buildErrorPage(errorTitle, errorMessage) }

	if (atomicState.backgroundActionInProgress == null) {
		logDebug "Performing Package Matching"
		atomicState.backgroundActionInProgress = true
		performPackageMatchup()
	}
	if (atomicState.backgroundActionInProgress != false) {
		return dynamicPage(name: "prefPkgMatchUpVerify", title: "", nextPage: "prefPkgMatchUpVerify", install: false, uninstall: false, refreshInterval: 2) {
			displayHeader(' MatchUp')
			section {
				showHideNextButton(false)
				paragraph "<b>Matching Installed Apps and Drivers</b>"
				paragraph "Matching packages... Please wait..."
				paragraph getBackgroundStatusMessage()
			}
		}
	}
	else {
		if (state.fastTrackResults) { packagesMatchingInstalledEntries = state.fastTrackResults }
		if (packagesMatchingInstalledEntries?.size() > 0) {
			def itemsForList = [:]
			for (pkg in packagesMatchingInstalledEntries) {

				def appAndDriverMatches = ((pkg.matchedApps?.collect { it -> it.title ?: it['title'] } ?: []) + (pkg.matchedDrivers?.collect { it -> it.title ?: it['title'] } ?: [])).join(", ")
				itemsForList << ["${pkg.location}":"${pkg.name} - matched (${appAndDriverMatches})"]
			}
			itemsForList = itemsForList.sort { it-> it.value}
			state.matchUpSelectionOptions = itemsForList.keySet() as List
			return dynamicPage(name: "prefPkgMatchUpVerify", title: "", nextPage: "prefPkgMatchUpComplete", install: false, uninstall: false) {
				displayHeader(' MatchUp')
				section {
					paragraph "<b>Found Matching Packages</b>"
					paragraph "The following matches were found. There is a possibility that some may have matched incorrectly. Only check off the items that you believe are correct."
					input "pkgMatches", "enum", title: "Choose packages to match", required: true, multiple: true, options: itemsForList
					input "btnSelectAllMatches", "button", title: "Select All Matches", width: 3
					input "pkgUpToDate", "bool", title: "Assume that packages are up-to-date? If set, the currently installed version will be marked as up-to-date. If not set, next time you run an update check this package will be updated."
				}
				if (!state.firstRun) {
					section {
						paragraph "<hr>"
						input "btnMainMenu", "button", title: "Main Menu", width: 3
					}
				}
			}
		}
		else {
			state.remove("matchUpSelectionOptions")
			state.firstRun = false
			return complete("Match Up Complete", "No matching packages were found, click Next to return to the Main Menu.")
		}

	}
}

def performPackageMatchup() {
	if (!login())
	    return triggerError("Error logging in to hub", "An error occurred logging into the hub. Please verify your Hub Security username and password.", false)

	if (!matchMethod) {
		standardMatchupFallback()
		return
	}
	state.matchedPackages = []    // Clear previous matches to ensure a fresh test

	def allInstalledApps = getAppList().collect { it ->
		[
			id       : it.id.toString(),
			title    : (it.title ?: it.label ?: it.name ?: "Unknown").toString(),
			namespace: it.namespace?.toString() ?: ""
		]
	}

	def allInstalledDrivers = getDriverList().collect { it ->
		[
			id       : it.id.toString(),
			title    : (it.title ?: it.label ?: it.name ?: "Unknown").toString(),
			namespace: it.namespace?.toString() ?: ""
		]
	}

	// Filter out anything that already has an associated package in HPM's state
	state.manifests.each { uri, manifest ->
		manifest.apps?.each { app ->
			if (app.heID != null) {
			    allInstalledApps.removeIf { it.id == app.heID.toString() }
			}
		}
		manifest.drivers?.each { driver ->
			if (driver.heID != null) {
			    allInstalledDrivers.removeIf { it.id == driver.heID.toString() }
			}
		}
	}

	def postBody = [
		allInstalledApps: allInstalledApps,
		allInstalledDrivers: allInstalledDrivers
	]

	packagesMatchingInstalledEntries = []
	def params = [
		uri: preBuiltUrl,
		body: postBody,
		requestContentType: "application/json",
		contentType: "application/json",
		timeout: 30 
	]

	logDebug "HPM: Sending metadata to Fast-Track server."

	try {
		httpPost(params) { response ->
			if (response.status == 200 && response.data instanceof List) {
				setBackgroundStatusMessage("HPM: Fast-Track matched ${response.data.size()} packages.")

				def packagesToMatchAgainst = response.data
				packagesMatchingInstalledEntries = [] 

				for (pkg in packagesToMatchAgainst) {
					def matchedInstalledApps = []
					def matchedInstalledDrivers = []

					// Match Apps back to real Hubitat objects
					pkg.matchedApps?.each { sApp ->
						def localMatch = allInstalledApps.find { it.id == sApp.id.toString() }
						if (localMatch) matchedInstalledApps << localMatch
					}

					// Match Drivers back to real Hubitat objects
					pkg.matchedDrivers?.each { sDrv ->
						def localMatch = allInstalledDrivers.find { it.id == sDrv.id.toString() }
						if (localMatch) matchedInstalledDrivers << localMatch
					}

					// Populate and add to the UI list
					if (matchedInstalledApps.size() > 0 || matchedInstalledDrivers.size() > 0) {
						pkg.matchedApps = matchedInstalledApps
						pkg.matchedDrivers = matchedInstalledDrivers
						packagesMatchingInstalledEntries << pkg
					}
				}

				// Move status updates OUTSIDE the for loop
				state.fastTrackResults = packagesMatchingInstalledEntries
				setBackgroundStatusMessage("Matchup complete")
				atomicState.backgroundActionInProgress = false
				return 

			} else {
		        log.warn "HPM: Server returned unexpected data format. Falling back."
		        standardMatchupFallback()
			}
		}
	} catch (e) {
		log.error "HPM: Fast-Track failed. Error: ${e}"
		standardMatchupFallback()
	}
}

// Helper to keep the code clean
def standardMatchupFallback() {
	updateRepositoryListing()
	getMultipleJSONFiles(installedRepositories, performMatchupRepoRefreshComplete, performMatchupRepoRefreshStatus)
}

def performMatchupRepoRefreshComplete(results, data) {
	def packageManifests = []
	def packageNames = [:]
	setBackgroundStatusMessage("Downloading package manifests")
	def manifestData = [:]
	for (uri in results.keySet()) {
		def repoName = getRepoName(uri)
		def result = results[uri]
		def fileContents = result.result
		if (fileContents == null) {
			setBackgroundStatusMessage("Unable to Refresh ${repoName ?: uri}", "warn")
			continue
		}

		for (pkg in fileContents.packages) {
			if (packageManifests.contains(pkg.location)) {
				logInfo "Skipping duplicate manifest ${pkg.location} Please notify the package developer."
				continue
			}
			packageManifests << pkg.location
			packageNames[pkg.location] = pkg.name
			manifestData[pkg.location] = [url: uri, githubUrl: fileContents.githubUrl, payPalUrl: fileContents.payPalUrl]
		}
	}
	getMultipleJSONFiles(packageManifests, performMatchupManifestsComplete, performMatchupManifestsStatus, [manifestData: manifestData, packageNames: packageNames])
}

def performMatchupRepoRefreshStatus(uri, data) {
	def repoName = getRepoName(uri)
	setBackgroundStatusMessage("Refreshed: ${repoName}")
}

def performMatchupManifestsStatus(uri, data) {

}

def performMatchupManifestsComplete(results, data) {
	setBackgroundStatusMessage("Retrieving list of installed apps")
	def allInstalledApps = getAppList()
	setBackgroundStatusMessage("Retrieving list of installed drivers")
	def allInstalledDrivers = getDriverList()

	// Filter out anything that already has an associated package
	for (manifest in state.manifests) {
		for (app in manifest.value.apps) {
			if (app.heID != null)
				allInstalledApps.removeIf {it -> it.id == app.heID}
		}
		for (driver in manifest.value.drivers) {
			if (driver.heID != null)
				allInstalledDrivers.removeIf {it -> it.id == driver.heID}
		}
	}

	def packagesToMatchAgainst = []
	for (uri in results.keySet()) {
		def result = results[uri]
		def manifestContents = result.result
		if (manifestContents == null)
			logInfo "Ignoring an incomplete manifest ${uri}. Please notify the package developer."
		else {
			def pkgDetails = [
				gitHubUrl: data.manifestData[uri].gitHubUrl,
				payPalUrl: data.manifestData[uri].payPalUrl,
				repository: getRepoName(data.manifestData[uri].url),
				name: data.packageNames[uri],
				location: uri,
				manifest: manifestContents
			]
			packagesToMatchAgainst << pkgDetails
		}
	}

	packagesMatchingInstalledEntries = []
	setBackgroundStatusMessage("Matching up packages")
	for (pkg in packagesToMatchAgainst) {
		def matchedInstalledApps = []
		def matchedInstalledDrivers = []

		for (app in pkg.manifest.apps) {
			def appsToAdd = findMatchingAppOrDriver(allInstalledApps, app)
			if (appsToAdd != null)
				matchedInstalledApps << appsToAdd
		}
		for (driver in pkg.manifest.drivers) {
			def driversToAdd = findMatchingAppOrDriver(allInstalledDrivers, driver)
			if (driversToAdd != null)
				matchedInstalledDrivers << driversToAdd
		}
		if (matchedInstalledApps?.size() > 0 || matchedInstalledDrivers?.size() > 0) {
			pkg.matchedApps = matchedInstalledApps
			pkg.matchedDrivers = matchedInstalledDrivers
			packagesMatchingInstalledEntries << pkg
		}
	}

	atomicState.backgroundActionInProgress = false
}

def prefPkgMatchUpComplete() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgMatchUpComplete"

	for (match in pkgMatches) {
		def matchFromState = packagesMatchingInstalledEntries.find {it -> it.location == match}
		if (matchFromState) {
			def manifest = matchFromState.manifest
			def installedApps = matchFromState.matchedApps
			def installedDrivers = matchFromState.matchedDrivers
			if (!pkgUpToDate && manifest.version != null)
				manifest.version = "0.0"
			for (app in manifest.apps) {
				def installedApp = findMatchingAppOrDriver(installedApps, app)
				if (installedApp != null) {
					app.heID = installedApp.id
					if (!pkgUpToDate && app.version != null)
						app.version = "0.0"
				}
			}

			for (driver in manifest.drivers) {
				def installedDriver = findMatchingAppOrDriver(installedDrivers, driver)
				if (installedDriver != null) {
					driver.heID = installedDriver.id
					if (!pkgUpToDate && driver.version != null)
						driver.version = "0.0"
				}
			}
			if (state.manifests[match])
				copyInstalledItemsToNewManifest(state.manifests[match], manifest)
			if (matchFromState.gitHubUrl != null)
				manifest.gitHubUrl = matchFromState.gitHubUrl
			if (matchFromState.payPalUrl != null)
				manifest.payPalUrl = matchFromState.payPalUrl
			state.manifests[match] = manifest
			minimizeStoredManifests()
		}
	}
	state.fastTrackResults = null
	state.remove("matchUpSelectionOptions")
	state.firstRun = false
	return dynamicPage(name: "prefPkgMatchUpComplete", title: "", install: true, uninstall: false) {
		displayHeader(' MatchUp')
		section {
			paragraph "<b>Match Up Complete</b>"
			if (pkgUpToDate)
				paragraph "The selected packages have been marked as installed. Click Done to continue."
			else
				paragraph "The selected packages have been marked as installed. Click Done to continue. If you wish to update the packages to the latest version, run an <b>Update</b>."
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgUnMatch() {
	if (state.mainMenu)
		return prefOptions()
	state.remove("UnMatch")
	logDebug "prefPkgUnMatch"

	def pkgsToList = getInstalledPackages(false)

	return dynamicPage(name: "prefPkgUnMatch", title: "", nextPage: "prefPkgUnMatchVerify", install: false, uninstall: false) {
		displayHeader(' UnMatch')
		section {
			paragraph "<b>Package UnMatch</b>"
			input "pkgUnMatch", "enum", title: "Choose packages to un-match", required: true, multiple: true, options: pkgsToList
		}
		section {
//			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgUnMatchVerify() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgUnMatchVerify"

	return dynamicPage(name: "prefPkgUnMatchVerify", title: "", nextPage: "prefPkgUnMatchComplete", install: false, uninstall: false) {
		displayHeader(' UnMatch')
		section {
			paragraph "<b>Un-Match Confirm</b>"
			paragraph "The following packages will be Un-Matched:"

			def str = "<ul>"
			for (pkgToUnM in pkgUnMatch) {
				def pkg = state.manifests[pkgToUnM]
				for (app in pkg.apps) {
					if (app.heID != null)
						str += "<li>${app.name} (App)</li>"
				}

				for (driver in pkg.drivers) {
					if (driver.heID != null)
						str += "<li>${driver.name} (Device Driver)</li>"
				}

				for (bundle in pkg.bundles) {
					if (bundle.name != null)
						str += "<li>${bundle.name} (Bundle)</li>"
				}
			}
			str += "</ul>"
			paragraph str
			paragraph "Please be sure to follow this with a Match Up. Click Next to continue."
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgUnMatchComplete() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgUnMatchComplete"

	for (pkgToUnM in pkgUnMatch) {
		state.manifests.remove(pkgToUnM)
	}

	return dynamicPage(name: "prefPkgUnMatchComplete", title: "", install: true, uninstall: false) {
		displayHeader(' UnMatch')
		section {
			paragraph "<b>Un-Match Complete</b>"
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgView() {
	if (state.mainMenu)
		return prefOptions()
	if (state.UnManaged) 
		return prefPkgViewUnmanaged()
	logDebug "prefPkgView"

	def appsManaged = []
	def driversManaged = []

	def str = "<ul>"

	def sortedPkgs = state.manifests.sort{ it-> it.value.packageName}
	for (pkg in sortedPkgs) {
		def prependBar = false
		str += "<li><b>${pkg.value.packageName}</b>"
		if (pkg.value.documentationLink?.trim()) {
			str += " <a href='${pkg.value.documentationLink}' target='_blank'>Documentation</a> "
			prependBar = true
		}
		if (pkg.value.communityLink?.trim()) {
			if (prependBar)
				str += "|"
			str += " <a href='${pkg.value.communityLink}' target='_blank'>Community Thread</a> "
			prependBar = true
		}
		if (pkg.value.payPalUrl?.trim()) {
			if (prependBar)
				str += "|"
			str += " <a href='${pkg.value.payPalUrl}' target='_blank'>Donate</a>"
		}
		str += "<ul>"
		for (bundle in pkg.value.bundles?.sort { it -> it.name}) {
			str += "<li>${bundle.name} v${getItemVersion(bundle) ?: getItemVersion(pkg.value)} (bundle)</li>"
		}
		for (app in pkg.value.apps?.sort { it -> it.name}) {
			if (app.heID != null)
				str += "<li>${app.name} v${getItemVersion(app) ?: getItemVersion(pkg.value)} (app)</li>"
		}
		for (driver in pkg.value.drivers?.sort { it -> it.name}) {
			if (driver.heID != null)
				str += "<li>${driver.name} v${getItemVersion(driver) ?: getItemVersion(pkg.value)} (driver)</li>"
		}
		str += "</ul></li>"
	}
	str += "</ul>"


	return dynamicPage(name: "prefPkgView", title: "", install: true, uninstall: false) {
		displayHeader(' View')
		section {
			paragraph "<b>View Apps and Drivers</b>"
			paragraph "The apps and drivers listed below are managed by the Hubitat Package Manager."
			paragraph str
		}
		section {
			paragraph "<hr>"
			input "btnPkgUnmanaged", "button", title: "List Unmanaged Packages", width: 3
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def prefPkgViewUnmanaged() {
	if (state.mainMenu)
		return prefOptions()
	logDebug "prefPkgViewUnmanaged"
	state.remove("UnManaged")

	def unmanaged = getUnmanagedItems()
	def str = "<ul>"
	if (unmanaged.apps?.size() > 0) {
		unmanaged.apps.each { app ->
			str += "<li>${app.title}"
			str += "</li>"
		}
	}
	str += "</ul>"
	unManApps = str

	str = "<ul>"
	if (unmanaged.drivers?.size() > 0) {
		unmanaged.drivers.each { driver ->
			str += "<li>${driver.title}"
			str += "</li>"
		}
	}
	str += "</ul>"

	return dynamicPage(name: "prefPkgViewUnmanaged", title: "", install: true, uninstall: false) {
		displayHeader(' View')
		section {
			paragraph "<b>View Unmanaged Apps and Drivers</b>"
			paragraph "View local, manually installed apps and drivers NOT managed by any HPM package."
			paragraph "<b>Manually Installed Apps</b>"
			paragraph unManApps
			paragraph "<b>Manually Installed Drivers</b>"
			paragraph str
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def getUnmanagedItems() {
	def managedAppHeIDs    = [] as Set
	def managedDriverHeIDs = [] as Set
	
	state.manifests?.each { manifestUrl, manifest ->
	    manifest?.apps?.each    { app    -> if (app?.heID != null) managedAppHeIDs    << app.heID.toString() }
	    manifest?.drivers?.each { driver -> if (driver?.heID != null) managedDriverHeIDs << driver.heID.toString() }
	}
	
	def allApps    = getAppList()
	def allDrivers = getDriverList()
	def unmanagedApps    = allApps?.findAll    { !(it.id?.toString() in managedAppHeIDs) }?.sort { it.title } ?: []
	def unmanagedDrivers = allDrivers?.findAll { !(it.id?.toString() in managedDriverHeIDs) }?.sort { it.title } ?: []
	
	return [apps: unmanagedApps, drivers: unmanagedDrivers]
}

def prefError() {
	if (state.mainMenu)
		return prefOptions()
	return buildErrorPage(errorTitle, errorMessage)
}

def buildErrorPage(title, message) {
	return dynamicPage(name: "prefError", title: "", install: true, uninstall: false) {
		displayHeader()
		section {
			paragraph "<b>${title}</b>"
			paragraph message
			showHideNextButton(true)
		}
		section {
			paragraph "<hr>"
			input "btnMainMenu", "button", title: "Main Menu", width: 3
		}
	}
}

def buildNotification(text) {
	if (notifyIncludeHubName)
		return "${location.name} - ${text}"
	else
		return text
}

def checkForUpdates() {
	updateRepositoryListing()
	def allUpgradeCount = 0
	def packagesWithLabels = performUpdateCheck()
	def packagesWithUpdates = packagesWithLabels?.keySet() as List


	if (packagesWithUpdates?.size() == 0) {
		app.updateLabel("Hubitat Package Manager")
		state.updatesNotified = false
	}
	else {
		allUpgradeCount = packagesWithUpdates?.size()?: 0
		app.updateLabel("Hubitat Package Manager <span style='color:green'>Updates Available</span>")

		if (notifyUpdatesAvailable && !state.updatesNotified) {
			logDebug "Sending update notification"
			state.updatesNotified = true
			notifyDevices*.deviceNotification(buildNotification("Hubitat Package updates are available"))
		}

		if (autoUpdateMode != "Never") {
			if (autoUpdateMode == "Include") {
				packagesWithUpdates.removeIf { hasUpdate -> appsToAutoUpdate.find { it == hasUpdate} == null }
			}
			else if (autoUpdateMode == "Exclude") {
				packagesWithUpdates.removeIf { hasUpdate -> appsNotToAutoUpdate.find { it == hasUpdate} != null }
			}

			if (packagesWithUpdates?.size() > 0) {
				def hpmPackageLocation = state.repositoryListingJSON.hpm?.location
				def hpmSelfUpdateSelected = hpmPackageLocation != null && packagesWithUpdates.contains(hpmPackageLocation)
				def editorLoginRequired = packagesWithUpdates.any { it != hpmPackageLocation } ||
					(hpmSelfUpdateSelected && !verifyHEVersion("2.5.3.103"))
				if (editorLoginRequired && isHubSecurityEnabled() && !hpmSecurity) {
					log.error "Hub security is enabled but not configured in Package Manager. Updates cannot be installed."
					if (notifyOnFailure) {
						notifyUpdateFailureDevices*.deviceNotification(buildNotification("Hub security is enabled but not configured in Package Manager. Updates cannot be installed."))
					}
					return
				}

				app.updateSetting("pkgsToUpdate", packagesWithUpdates)
				pkgsToUpdate = packagesWithUpdates
				def result = null
				try {
					result = performUpdates(true)
					if (result.success == true) {
						if (packagesWithUpdates.size() < allUpgradeCount) {
							app.updateLabel("Hubitat Package Manager <span style='color:green'>Updates Available</span>")
						}
						else {
							app.updateLabel("Hubitat Package Manager")
						}
						if (notifyOnSuccess) {
							if (!notifySpecificPackages && result.selfUpdatePending != true) {
								notifyUpdateSuccessDevices*.deviceNotification(buildNotification("The packages were updated successfully"))
							}
						}
					}
					else {
						log.warn "Automatic update failure: ${result}"
						if (notifyOnFailure) {
							if (!notifySpecificPackages) {
								notifyUpdateFailureDevices*.deviceNotification(buildNotification("One or more packages failed to automatically update. Check the logs for more information"))
							}
						}
					}
				}
				catch (e) {
					log.warn "Automatic update failure: ${e}"
					if (notifyOnFailure) {
						if (!notifySpecificPackages || result == null) {
							notifyUpdateFailureDevices*.deviceNotification(buildNotification("One or more packages failed to automatically update. Check the logs for more information"))
						}
					}
				}
				if (notifySpecificPackages && result != null) {
					if (notifyOnSuccess) {
						for (successful in result.succeeded) {
							logDebug successful
							logDebug state.manifests[successful].packageName
							notifyUpdateSuccessDevices*.deviceNotification(buildNotification("${state.manifests[successful].packageName} was updated successfully"))
						}
					}
					if (notifyOnFailure) {
						for (failed in result.failed) {
							notifyUpdateFailureDevices*.deviceNotification(buildNotification("${state.manifests[failed].packageName} failed to update"))
						}
					}
				}
				if (result?.selfUpdatePending == true) {
					runInMillis(1000, "performHpmSelfUpdate", [overwrite: true])
					logDebug "HPM self-update scheduled; ending the automatic-update invocation"
					return
				}
			}
		}
	}
}

def clearStateSettings(clearProgress) {
	installMode = null
	app.removeSetting("appsToInstall")
	app.removeSetting("appsToModify")
	app.removeSetting("bundlesToInstall")
	app.removeSetting("driversToInstall")
	app.removeSetting("driversToModify")
	app.removeSetting("launchInstaller")
	app.removeSetting("pkgCategory")
	app.removeSetting("pkgInstall")
	app.removeSetting("pkgMatches")
	app.removeSetting("pkgModify")
	app.removeSetting("pkgRepair")
	app.removeSetting("pkgSearch")
	app.removeSetting("pkgsToAddOpt")
	app.removeSetting("pkgsToUpdate")
	app.removeSetting("pkgTags")
	app.removeSetting("pkgUninstall")
	app.removeSetting("pkgUpToDate")
	packagesWithUpdates = [:]
	updateDetails = [:]
	packagesMatchingInstalledEntries = []
	optionalItemsToShow = [:]
	state.customRepo = false
	state.remove("UnMatch")
	app.removeSetting("customRepo")
	if (clearProgress) {
		statusMessage = ""
		atomicState.backgroundActionInProgress = null
		errorOccurred = null
		errorTitle = null
		errorMessage = null
	}

	// Things that used to be in state that are not any longer. Clean up
	atomicState.remove("completedActions")
	atomicState.remove("error")
	atomicState.remove("errorMessage")
	atomicState.remove("errorTitle")
	atomicState.remove("inProgress")
	atomicState.remove("statusMessage")
	state.remove("action")
	state.remove("appsToUninstall")
	state.remove("driversToUninstall")
	state.remove("matchUpSelectionOptions")
	state.remove("needsUpdate")
	state.remove("packagesWithMatches")
	state.remove("packageToInstall")
	state.remove("releaseNotes")
	state.remove("status")
	state.remove("specificPackageItemsToUpgrade")
	state.remove("updateManifest")
}

def initializeRollbackState(action) {
	installAction = action
	completedActions = [:]
	completedActions["appInstalls"] = []
	completedActions["driverInstalls"] = []
	completedActions["appUninstalls"] = []
	completedActions["driverUninstalls"] = []
	completedActions["appUpgrades"] = []
	completedActions["driverUpgrades"] = []
	completedActions["fileUninstalls"] = []
	completedActions["fileInstalls"] = []
	completedActions["fileUpgrades"] = []
	completedActions["bundleUninstalls"] = []
	completedActions["bundleInstalls"] = []
}

def getInstalledPackages(onlyWithOptional) {
	def pkgsToList = [:]
	for (pkg in state.manifests) {
		if (!onlyWithOptional || pkg.value.apps?.find {it -> it.required == false } || pkg.value.drivers?.find {it -> it.required == false })
			pkgsToList[pkg.key] = pkg.value.packageName
	}
	pkgsToList = pkgsToList.sort { it -> it.value }
	return pkgsToList
}

def isAppInstalled(manifest, id) {
	for (app in manifest.apps) {
		if (app.id == id) {
			if (app.heID != null)
				return true
			else
				return false
		}
	}
	return false
}

def isDriverInstalled(manifest, id) {
	for (driver in manifest.drivers) {
		if (driver.id == id) {
			if (driver.heID != null)
				return true
			else
				return false
		}
	}
	return false
}

def isBundleInstalled(manifest, id) {
	for (bundle in manifest.bundles) {
		if (bundle.id == id) {
			if (bundle.heID != null) // does the bundle get a heID
				return true
			else
				return false
		}
	}
	return false
}

def getBundleById(manifest, id) {
	for (bundle in manifest.bundles) {
		if (bundle.id == id) {
			return bundle
		}
	}
	return null
}

def getAppById(manifest, id) {
	for (app in manifest?.apps) {
		if (app.id == id) {
			return app
		}
	}
	return null
}

def getDriverById(manifest, id) {
	for (driver in manifest?.drivers) {
		if (driver.id == id) {
			return driver
		}
	}
	return null
}

def getAppByHEId(manifest, id) {
	for (app in manifest.apps) {
		if (app.heID == id) {
			return app
		}
	}
	return null
}

def getDriverByHEId(manifest, id) {
	for (driver in manifest.drivers) {
		if (driver.heID == id) {
			return driver
		}
	}
	return null
}

def getInstalledOptionalApps(manifest) {
	def result = []
	for (app in manifest.apps) {
		if (app.heID != null && app.required == false) {
			result << app.id
		}
	}
	return result
}

def getInstalledOptionalDrivers(manifest) {
	def result = []
	for (driver in manifest.drivers) {
		if (driver.heID != null && driver.required == false) {
			result << driver.id
		}
	}
	return result
}

def downloadFile(file) {
	try {
		def params = [
			uri: file,
			requestContentType: "application/json",
			contentType: "application/json",
			textParser: true,
			timeout: 300
		]
		def result = null
		httpGet(params) { resp ->
			result = resp.data.text
		}
		return result
	}
	catch (e) {
		logInfo "Skip download of ${file}: ${e} Please notify the package developer."
		return null
	}
}

def downloadFileBinary(file) {
    logInfo "In new test routine"
//    def fileName = file.tokenize('/')[-1]
	try {
		def params = [
			uri: file,
			requestContentType: "application/octet-stream",
			contentType: "application/octet-stream",
			timeout: 300
		]
		def result = null
		httpGet(params) { response ->
            if (response.status == 200) {
                // The binary data is in response.data
                byte[] fileBytes = response.data.getBytes()

                result = fileBytes
            }
        }
        logInfo "returning result data"
		return result
	}
	catch (e) {
		logInfo "Skip download of ${file}: ${e} Please notify the package developer."
		return null
	}
}

def downloadFileAsync(String file, String callback, Map data = null) {
	try {
		def params = [
			uri: file,
			requestContentType: "application/json",
			contentType: "text/plain",
			timeout: 300
		]
		asynchttpGet(downloadFileAsyncCallback, params, [callback: callback, data: data, file: file])
	}
	catch (e) {
		logInfo "Skip download of ${file}: ${e} Please notify the package developer."
		return null
	}
}

def downloadFileAsyncCallback(resp, data) {
	def result = null
	try {
		if (resp.status >= 200 && resp.status <= 299)
			result = resp.data
		else
			logInfo "Skip download of ${data['file']}: Received response ${resp.status} Please notify the package developer."
	}
	catch (e) {
		logInfo "Skip download of ${data['file']}: ${e} Please notify the package developer."
	}
	this."${data['callback']}"(result, data['data'])
}

def getJSONFile(uri) {
	try {
		def fileContents = downloadFile(uri)
		return new groovy.json.JsonSlurper().parseText(fileContents)
	}
	catch (e) {
		return null
	}
}

def getMultipleJSONFilesCallback(resp, data) {
	def result = null
	"${data.statusCallback}"(data.uri, data.uri)
	synchronized (downloadQueue) {
		downloadQueue[data.batchid]?.results[data.uri]?.result = resp
		downloadQueue[data.batchid]?.results[data.uri]?.complete = true

		def queuedItem = downloadQueue[data.batchid].results.find { k, v -> v.queued == true}
		if (queuedItem != null) {
			def itemValue = queuedItem.value
			itemValue.queued = false
			getJSONFileAsync(queuedItem.key, getMultipleJSONFilesCallback, [batchid: data.batchid, uri: queuedItem.key, callback: itemValue.callback, statusCallback: itemValue.statusCallback, data: itemValue.data])
		}
		else if (downloadQueue[data.batchid].results.count { k, v -> v.complete == true} == downloadQueue[data.batchid].totalBatchSize) {
			result = downloadQueue[data.batchid].results
		}
	}
	if (result != null)
		"${data.callback}"(result, data.data)
}

def getMultipleJSONFiles(uriList, completeCallback, statusCallback, data = null) {
	def batchid = UUID.randomUUID().toString()
	synchronized (downloadQueue) {
		def itemsToRemove = []
		for (batch in downloadQueue.keySet()) {
			if (downloadQueue[batch].totalBatchSize == downloadQueue[batch].results.count { k, v -> v.complete == true}) {
				itemsToRemove << batch
			}
		}
		for (removeItem in itemsToRemove) {
			downloadQueue.remove(removeItem)
		}

		downloadQueue[batchid] = [totalBatchSize: uriList.size(), results: [:]]

		for (uri in uriList) {
			if (downloadQueue[batchid].results.count { k, v -> v.queued == false} < maxDownloadQueueSize) {
				downloadQueue[batchid].results[uri] = [complete: false, result: null, queued: false]
				getJSONFileAsync(uri, getMultipleJSONFilesCallback, [batchid: batchid, uri: uri, callback: completeCallback, statusCallback: statusCallback, data: data])
			}
			else {
				downloadQueue[batchid].results[uri] = [complete: false, result: null, queued: true, callback: completeCallback, statusCallback: statusCallback, data: data]
			}
		}
	}
}

def getJSONFileAsync(String uri, String callback, Map data = null) {
	try{
		downloadFileAsync(uri, getJSONAsyncResult, [callback: callback, data: data])
	}
	catch (e) {
		return null
	}
}

def getJSONAsyncResult(resp, data) {
	def result = null
	try {
		result = new groovy.json.JsonSlurper().parseText(resp)
	}
	catch (e) {

	}
	this."${data['callback']}"(result, data['data'])
}

def getOptionalAppsFromManifest(manifest) {
	def appsList = [:]
	for (app in manifest?.apps) {
		if (app.required == false)
			appsList << ["${app.id}":app.name]
	}
	return appsList
}

def getOptionalDriversFromManifest(manifest) {
	def driversList = [:]
	for (driver in manifest?.drivers) {
		if (driver.required == false)
			driversList << ["${driver.id}":driver.name]
	}
	return driversList
}

def getOptionalBundlesFromManifest(manifest) {
	def bundlesList = [:]
	for (bundle in manifest?.bundles) {
		if (bundle.required == false)
			bundlesList << ["${bundle.id}":bundle.name]
	}
	return bundlesList
}

def getRequiredAppsFromManifest(manifest) {
	def appsList = [:]
	for (app in manifest.apps) {
		if (app.required == true || app.required == "true")
			appsList << ["${app.id}":app]
	}
	return appsList
}

def getRequiredDriversFromManifest(manifest) {
	def driversList = [:]
	for (driver in manifest.drivers) {
		if (driver.required == true || driver.required == "true")
			driversList << ["${driver.id}":driver]
	}
	return driversList
}

def getRequiredBundlesFromManifest(manifest) {
	def bundlesList = [:]
	for (bundle in manifest.bundles) {
		if (bundle.required == true || bundle.required == "true")
			bundlesList << ["${bundle.id}":bundle]
	}
	return bundlesList
}

def getInstalledManifest(pkgId) {
	for (pkg in state.manifests) {
		if (pkg.key == pkgId)
			return pkg.value
	}
	return null
}

def verifyHEVersion(versionStr) {
	if (versionStr.size() <1) return false
	def installedVersionParts = location.hub.firmwareVersionString.split(/\./)
	def requiredVersionParts = versionStr.split(/\./)

	for (def i = 0; i < requiredVersionParts.size(); i++) {
		if (i >= installedVersionParts.size()) {
			return false
		}
		def installedPart = installedVersionParts[i].toInteger()
		def requiredPart = requiredVersionParts[i].toInteger()
		if (installedPart < requiredPart) {
			return false
		}
		else if (installedPart > requiredPart) {
			return true
		}
	}
	return true
}

def compareVersions(oldVersion, newVersion) {
	newVersion = newVersion.replaceAll("[^\\d.]", "")
	oldVersion = oldVersion?.replaceAll("[^\\d.]", "")

	if (newVersion == oldVersion)
		return 0

	def oldVersionParts = oldVersion?.split(/\./)
	def newVersionParts = newVersion.split(/\./)

	for (def i = 0; i < newVersionParts.size(); i++) {
		if (i >= oldVersionParts.size()) {
			return 1
		}
		def oldPart = oldVersionParts[i].toInteger()
		def newPart = newVersionParts[i].toInteger()
		if (oldPart < newPart) {
			return 1
		}
	}
	return -1
}

def newVersionAvailable(item, installedItem, beta) {
	def result = [newVersion: false, forceProduction: false]
	def versionStr = beta && item.betaVersion != null ? item?.betaVersion : item?.version
	def installedVersionStr = installedItem.beta ? (installedItem?.betaVersion ?: installedItem?.version) : installedItem?.version

	if (versionStr == null)
		return result
	if (installedVersionStr == null) {
		result.newVersion = true
		return result // Version scheme has changed, force an upgrade
	}

	if (compareVersions(versionStr, item?.version) != -1) {
		result.forceProduction = true
		versionStr = item?.version
	}

	if (compareVersions(installedVersionStr, versionStr) > 0) {
		result.newVersion = true
		return result
	}

	if (versionStr == installedVersionStr && installedItem?.beta && versionStr == item?.version) {
		result.forceProduction = true
		result.newVersion = true
		return result
	}
	return result
}

def isHubSecurityEnabled() {
	def hubSecurityEnabled = false
	httpGet(
		[
			uri: getBaseUrl(),
			path: "/hub/edit",
			textParser: true,
			ignoreSSLIssues: true
		]
	) {
		resp ->
		hubSecurityEnabled = resp.data?.text?.contains("<title>Login</title>")
	}
	return hubSecurityEnabled
}

def login() {
	if (hpmSecurity) {
		def result = false
		try {
			httpPost(
				[
					uri: getBaseUrl(),
					path: "/login",
					query:
					[
						loginRedirect: "/"
					],
					body:
					[
						username: hpmUsername,
						password: hpmPassword,
						submit: "Login"
					],
					textParser: true,
					ignoreSSLIssues: true
				]
			)
			{ resp ->
				logDebug resp.data?.text 
				if (resp.data?.text?.contains("The login information you supplied was incorrect."))
					result = false
				else {
					state.cookie = resp?.headers?.'Set-Cookie'?.split(';')?.getAt(0)
					result = true
				}
			}
		}
		catch (e) {
			log.error "Error logging in: ${e}"
			result = false
		}
		return result
	}
	else
		return true
}

// App installation methods
def installApp(appCode) {
	try {
		def params = [
			uri: getBaseUrl(),
			path: "/app/save",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
				"Connection": 'keep-alive',
				"Cookie": state.cookie
			],
			body: [
				id: "",
				version: "",
				create: "",
				source: appCode
			],
			timeout: 420,
			ignoreSSLIssues: true
		]
		def result
		httpPost(params) { resp ->
			if (resp.headers."Location" != null) {
				result = resp.headers."Location".replaceAll("https?://127.0.0.1:(?:8080|8443)/app/editor/","")
				getAppSource(result)
				completedActions["appInstalls"] << result
			}
			else
				result = null
		}
		return result
	}
	catch (e) {
		log.error "Error installing app: ${e}"
	}
	return null
}

// def upgradeApp(id,appCode) {} moved to top

def uninstallApp(id) {
	if (location.hub.firmwareVersionString >= "2.3.8.128") {
		try {
			def params = [
				uri: getBaseUrl(),
				path: "/app/edit/deleteJsonSafe/$id", 
				headers: [
					"Cookie": state.cookie
				],
				timeout: 300,
				ignoreSSLIssues: true
			]
            result = false
 			httpGet(params) { resp ->
				if (resp.data.status == true) result = true
			}
			return result
		}
		catch (e) {
			log.error "Error uninstalling app ${e}"
			return false
		}

	} else {
		try {
			def params = [
				uri: getBaseUrl(),
				path: "/app/edit/update",
				requestContentType: "application/x-www-form-urlencoded",
				headers: [
					"Cookie": state.cookie
				],
				body: [
					id: id,
					"_action_delete": "Delete"
				],
				timeout: 300,
				textParser: true,
				ignoreSSLIssues: true
			]
			def result = true
			httpPost(params) { resp ->
				if (resp.data == null)
					result = true
				else {
					def matcherText = resp.data.text.replace("\n","").replace("\r","")
					def matcher = matcherText.find(/<div class="alert-close close" data-dismiss="alert" aria-label="Close"><span aria-hidden="true">&times;<\/span><\/div>(.+?)<\/div>/)
					if (matcher)
						result = false
				}
			}
			return result
		}
		catch (e) {
			log.error "Error uninstalling app ${e}"
			return false
		}
	}
}

def enableOAuth(id) {
	try {
		def params = [
			uri: getBaseUrl(),
			path: "/app/updateOAuth",
			headers: [
				"Cookie": state.cookie
			],
			query: [
				id: id,
				oauthEnabled: true
			],
			timeout: 300,
			ignoreSSLIssues: true
		]
		def result = false
		httpGet(params) { resp ->
			result = resp.data?.success == true || resp.data?.success?.toString() == "true"
		}
		if (result)
			return true
	}
	catch (e) {
		log.warn "Unable to use the OAuth endpoint for app ${id}; trying the legacy editor endpoint: ${e}"
	}
	def params = [
		uri: getBaseUrl(),
		path: "/app/edit/update",
		requestContentType: "application/x-www-form-urlencoded",
		headers: [
			"Cookie": state.cookie
		],
		body: [
			id: id,
			version: getAppVersion(id),
			oauthEnabled: "true",
			webServerRedirectUri: "",
			displayLink: "",
			_action_update: "Update"
		],
		timeout: 300,
		ignoreSSLIssues: true
	]
	def result = false
	httpPost(params) { resp ->
		result = true
	}
	return result
}

def enableOAuthBeforeUpgrade(app, appList, installedManifest) {
	if (!app.oauth)
		return true
	try {
		def installedApp = appList?.find { it.id?.toString() == app.heID?.toString() }
		def oauthEnabled = installedApp?.containsKey("oauth") ? installedApp.oauth : getAppById(installedManifest, app.id)?.oauth
		if (oauthEnabled)
			return true
		return enableOAuth(app.heID)
	}
	catch (e) {
		log.error "Error enabling OAuth for app ${app.name}: ${e}"
		return false
	}
}

def getAppSource(id) {
	return withHttpRetry("Error retrieving app source", 2, 1000) {
		def params = [
			uri: getBaseUrl(),
			path: "/app/ajax/code",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
				"Cookie": state.cookie
			],
			query: [
				id: id
			],
			timeout: 300,
			ignoreSSLIssues: true
		]
		def result
		httpGet(params) { resp ->
			result = resp.data.source
		}
		result
	}
}

def getAppVersion(id) {
	def params = [
		uri: getBaseUrl(),
		path: "/app/ajax/code",
		requestContentType: "application/x-www-form-urlencoded",
		headers: [
			"Cookie": state.cookie
		],
		query: [
			id: id
		],
		ignoreSSLIssues: true
	]
	def result
	httpGet(params) { resp ->
		def version
		try { version = resp.data?.version?.toString()?.toLong() } catch (ignored) {}
		if (version == null || version < 0) {
			def message = "Error retrieving app editor version for ${id}: response did not contain a usable numeric version"
			throw new IllegalStateException(message)
		}
		result = version
	}
	return result
}

// Driver installation methods
def installDriver(driverCode) {
	try {
		def params = [
			uri: getBaseUrl(),
			path: "/driver/save",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
	        		"Connection": 'keep-alive',
				"Cookie": state.cookie
			],
			body: [
				id: "",
				version: "",
				create: "",
				source: driverCode
			],
			timeout: 420,
			ignoreSSLIssues: true
		]
		def result
		httpPost(params) { resp ->
			if (resp.headers."Location" != null) {
				result = resp.headers."Location".replaceAll("https?://127.0.0.1:(?:8080|8443)/driver/editor/","")
				completedActions["driverInstalls"] << result
			}
			else
				result = null
		}
		return result
	}
	catch (e) {
		log.error "Error installing driver: ${e}"
	}
	return null
}

def upgradeDriver(id,appCode) {
	return withHttpRetry("Error upgrading driver", 2, 1000) {
		def params = [
			uri: getBaseUrl(),
			path: "/driver/ajax/update",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
	    			"Connection": 'keep-alive',
				"Cookie": state.cookie
			],
			body: [
				id: id,
				version: getDriverVersion(id),
				source: appCode
			],
			timeout: 420,
			ignoreSSLIssues: true
		]
		def result = false
		httpPost(params) { resp ->
			result = resp.data.status == "success"
			if (!result) {
				try { log.error "Error upgrading driver ${id}: server responded with non-success status, full response: ${resp.data}" } catch (ignored) {}
				recordLastUpgradeError("Error upgrading driver ${id}: non-success status, full response: ${resp.data}")
			}
		}
		result
	}
}

def uninstallDriver(id) {
	if (location.hub.firmwareVersionString >= "2.3.7.130") {
		try {
			def params = [
				uri: getBaseUrl(),
				path: "/driver/editor/deleteJson/$id", 
				headers: [
					"Cookie": state.cookie
				],
				timeout: 300,
				ignoreSSLIssues: true
			]
			result = false
 			httpGet(params) { resp ->
				if (resp.data.status == true) result = true
			}
			return result
		}
		catch (e) {
			log.error "Error uninstalling app ${e}"
			return false
		}

	} else {
		try {
			def params = [
				uri: getBaseUrl(),
				path: "/driver/editor/update",
				requestContentType: "application/x-www-form-urlencoded",
				headers: [
					"Cookie": state.cookie
				],
				body: [
					id: id,
					"_action_delete": "Delete"
				],
				timeout: 300,
				textParser: true,
				ignoreSSLIssues: true
			]
			def result = true
			httpPost(params) { resp ->
				if (resp.data == null)
					result = true
				else {
					def matcherText = resp.data.text.replace("\n","").replace("\r","")
					def matcher = matcherText.find(/<div class="alert-close close" data-dismiss="alert" aria-label="Close"><span aria-hidden="true">&times;<\/span><\/div>(.+?)<\/div>/)
					if (matcher)
						result = false
				}
			}
			return result
		}
		catch (e) {
			log.error "Error uninstalling driver: ${e}"
			return false
		}
	}
}

def getDriverSource(id) {
	return withHttpRetry("Error retrieving driver source", 2, 1000) {
		def params = [
			uri: getBaseUrl(),
			path: "/driver/ajax/code",
			requestContentType: "application/x-www-form-urlencoded",
			headers: [
				"Cookie": state.cookie
			],
			query: [
				id: id
			],
			timeout: 300,
			ignoreSSLIssues: true
		]
		def result
		httpGet(params) { resp ->
			result = resp.data.source
		}
		result
	}
}

def getDriverVersion(id) {
	def params = [
		uri: getBaseUrl(),
		path: "/driver/ajax/code",
		requestContentType: "application/x-www-form-urlencoded",
		headers: [
			"Cookie": state.cookie
		],
		query: [
			id: id
		],
		ignoreSSLIssues: true
	]
	def result
	httpGet(params) { resp ->
		def version
		try { version = resp.data?.version?.toString()?.toLong() } catch (ignored) {}
		if (version == null || version < 0) {
			def message = "Error retrieving driver editor version for ${id}: response did not contain a usable numeric version"
			throw new IllegalStateException(message)
		}
		result = version
	}
	return result
}

def waitForAppVersionChange(id, originalVersion, originalLastModified, maxWaitSeconds = 120) {
	def originalVersionNumber
	try { originalVersionNumber = originalVersion?.toString()?.toLong() } catch (ignored) {}
	if (originalVersionNumber == null || originalVersionNumber < 0) {
		def message = "Cannot poll app ${id} editor version: original version is not numeric (${originalVersion})"
		recordLastUpgradeError(message)
		return false
	}
	if (!originalLastModified) {
		def message = "Cannot poll app ${id} editor metadata: original lastModified is missing"
		recordLastUpgradeError(message)
		return false
	}

	def deadline = now() + (maxWaitSeconds * 1000L)
	while (true) {
		try {
			def currentLastModified
			def params = [
				uri: getBaseUrl(),
				path: "/hub2/userAppTypes",
				headers: [
					"Cookie": state.cookie
				],
				timeout: 30,
				ignoreSSLIssues: true
			]
			httpGet(params) { resp ->
				currentLastModified = resp.data?.find { it.id?.toString() == id?.toString() }?.lastModified?.toString()
			}
			if (currentLastModified && currentLastModified != originalLastModified.toString()) {
				return true
			}
		}
		catch (e) {
		}

		def remainingMs = deadline - now()
		if (remainingMs <= 0)
			break
		pauseExecution(Math.min(5000L, remainingMs).toInteger())
	}

	def message = "App ${id} editor metadata did not change within ${maxWaitSeconds} seconds after posting version ${originalVersion} timed out"
	recordLastUpgradeError(message)
	return false
}

// File Installation Methods
def installFile(id, fileName, contents) {
	if (location.hub.firmwareVersionString >= "2.3.4.134") {
	    try {
	      	uploadHubFile("${fileName}",contents.getBytes("UTF-8"))
	      	return true
		}
		catch (e) {
			log.error "Error installing file: ${e}"
		}
		return false
	} else {
	    try {
			def params = [
				uri: getBaseUrl(),
				path: "/hub/fileManager/upload",
				query: [
					"folder": "/"
				],
				headers: [
					"Cookie": state.cookie,
					"Content-Type": "multipart/form-data; boundary=----WebKitFormBoundaryDtoO2QfPwfhTjOuS"
				],
				body: """------WebKitFormBoundaryDtoO2QfPwfhTjOuS
Content-Disposition: form-data; name="uploadFile"; filename="${fileName}"
Content-Type: text/html

${contents}

------WebKitFormBoundaryDtoO2QfPwfhTjOuS
Content-Disposition: form-data; name="folder"


------WebKitFormBoundaryDtoO2QfPwfhTjOuS--""",
				timeout: 300,
				ignoreSSLIssues: true
			]
			httpPost(params) { resp ->

			}
			return true
		}
		catch (e) {
			log.error "Error installing file: ${e}"
		}
		return false
	}
}

def installFileBinary(id, fileName, contents) {
	if (location.hub.firmwareVersionString >= "2.3.4.134") {
		try {
			uploadHubFile("${fileName}",contents)
			return true
		}
		catch (e) {
			log.error "Error installing file: ${e}"
		}
		return false
	} else {
		try {
			def params = [
				uri: getBaseUrl(),
				path: "/hub/fileManager/upload",
				query: [
					"folder": "/"
				],
				headers: [
					"Cookie": state.cookie,
					"Content-Type": "multipart/form-data; boundary=----WebKitFormBoundaryDtoO2QfPwfhTjOuS"
				],
				body: """------WebKitFormBoundaryDtoO2QfPwfhTjOuS
Content-Disposition: form-data; name="uploadFile"; filename="${fileName}"
Content-Type: text/html

${contents}

------WebKitFormBoundaryDtoO2QfPwfhTjOuS
Content-Disposition: form-data; name="folder"


------WebKitFormBoundaryDtoO2QfPwfhTjOuS--""",
				timeout: 300,
				ignoreSSLIssues: true
			]
			httpPost(params) { resp ->

			}
			return true
		}
		catch (e) {
			log.error "Error installing file: ${e}"
		}
		return false
	}
}

def uninstallFile(id, fileName) {
	if (location.hub.firmwareVersionString >= "2.3.4.134") {
	    try {
	      	deleteHubFile("${fileName}")
	      	return true
		}
		catch (e) {
			log.error "Error installing file: ${e}"
		}
		return false
	} else {
	    try {
			def params = [
				uri: getBaseUrl(),
				path: "/hub/fileManager/delete",
				contentType: "application/json",
				requestContentType: "application/json",
				headers: [
					"Cookie": state.cookie
				],
				body: groovy.json.JsonOutput.toJson(
					name: "${fileName}",
					type: "file"
				),
				timeout: 300,
				ignoreSSLIssues: true
			]
			httpPost(params) { resp ->

			}
		return true
		}
		catch (e) {
			log.error "Error uninstalling file: ${e}"
		}
		return false
	}
}

// Bundle Installation Methods
def installBundle(bundleLocation, bundlePrimary=false) {
	if (location.hub.firmwareVersionString >= "2.3.8.108") {
		try {
			def params = [
				uri: "${getBaseUrl()}/bundle2/uploadZipFromUrl?url=${URLEncoder.encode(bundleLocation, "UTF-8")}&pwd=&private=$bundlePrimary",
	 			headers: [
					"Connection": 'keep-alive',
					"Cookie": state.cookie
				],
	 			timeout: 300,
				ignoreSSLIssues: true
			]

			httpGet(params) { resp ->
				result = resp.data.success
			}
			return result
		}
		catch (e) {
			log.error "Error installing bundle: ${e}"
		}
		return false

	} else {
		try {
      	  def params = [
      	      uri: getBaseUrl(),
      	      path: "/bundle/uploadZipFromUrl",
      	      headers: [
      	          "Accept": '*/*', // */
      	          "ContentType": 'text/plain; charset=utf-8',
			    "Connection": 'keep-alive',
      	          "Cookie": state.cookie
      	      ],
 			body: groovy.json.JsonOutput.toJson(
				url: bundleLocation,
				installer: bundlePrimary,
				pwd: ""
			),
      	      timeout: 420,
      	      ignoreSSLIssues: true
      	  ]
			httpPost(params) { resp ->

      	  }
			return true
		}
		catch (e) {
			log.error "Error installing bundle: ${e}"
		}
		return false
	}
}


def uninstallBundle(bundleName) {
// Bundles don't return an ID when added, the ID has to be extracted by scraping /bundles/list

// in platform v2.3.2 getInstalledBundlesList() was added,
//     A function returning a list of Maps with attributes id, name, and namespace, one Map per bundle

    if (location.hub.firmwareVersionString >= "2.3.2.120") {
    	  HEid = getInstalledBundlesList().findAll{it.name == bundleName}.id[0]
    }
    else {
	  def gIB = []
        def params = [
    	      uri: getBaseUrl(),
    	      path: "/bundle/list",
    	      contentType: "text/html",
    	      textParser: true,
    	      headers: [
	        "Connection": 'keep-alive',
	        "Cookie": cookie
    	      ],
    	      ignoreSSLIssues: true
    	  ]

    	  try {
    	      httpGet(params) { resp ->
			if(resp!= null) {
				def matcherText = resp.data.text.replace("\n","").replace("\r","")
				def matcher = matcherText.findAll(/(<tr class="bundle-row" data-bundle-id="[^<>]+">.*?<\/tr>)/).each {
					def allFields = it.findAll(/(<td .*?<\/td>)/) // { match,f -> return f }
					def id = it.find(/data-bundle-id="([^"]+)"/) { match,i -> return i.trim() }
					def name = allFields[0].find(/title="([^"]+)/) { match,t -> return t.trim() }
					gIB += [id:id,name:name]
    	          		}
    	         } else {
    	              log.error "Null Response"
    	              return false
    	          }
    	      }
    	  } catch (exception) {
    	      log.error "Read Ext Error: ${exception.message}"
    	      return false;
    	  }

    	  HEid = gIB.findAll{it.name == bundleName}.id[0]
    }

// let's delete the Bundle's HEid found above
    if (location.hub.firmwareVersionString >= "2.3.8.108") {
		try {
			def params = [
				uri: "${getBaseUrl()}/bundle/deleteJson/$HEid?full=true",
	 			headers: [
					"Connection": 'keep-alive',
					"Cookie": state.cookie
				],
				timeout: 300,
				ignoreSSLIssues: true
			]

			httpGet(params) { resp ->
				result = resp.data.success
			}
			return result
		}

		catch (e) {
			log.error "Error uninstalling file: ${e}"
		}

		return false

    } else {
		try {
			params = [
				uri: getBaseUrl(),
				path: "/bundle/delete/$HEid",
				headers: [
		        		"Connection": 'keep-alive',
					"Cookie": state.cookie
				],
				timeout: 300,
				ignoreSSLIssues: true
			]
			httpGet(params) { resp ->

			}
			return true
		}
		catch (e) {
			log.error "Error uninstalling file: ${e}"
		}
		return false
    }
}

def setBackgroundStatusMessage(msg, level="info") {
	if (statusMessage == null)
		statusMessage = ""
	if (level == "warn") log.warn msg
	if (settings?.txtEnable != false && level == "info") log.info msg
	statusMessage += "${msg}<br>"
}

def getBackgroundStatusMessage() {
	return statusMessage
}

def triggerError(title, message, runInBackground) {
	if (runInBackground == true)
		return message
	errorOccurred = true
	errorTitle = title
	errorMessage = message
}

def complete(title, message, done = false, appID = null) {
	installAction = null
	completedActions = null
	manifestForRollback = null
	clearStateSettings(false)

	def nextPage = "prefOptions"
	def install = false

	if (done) {
		install = true
		nextPage = ""
	}

	return dynamicPage(name: "prefComplete", title: "", install: install, uninstall: false, nextPage: nextPage) {
		displayHeader()
		section {
			paragraph "<b>${title}</b>"
			paragraph message
			showHideNextButton(true)
			if (appID != null)
				redirectToAppInstall(appID)
		}
	}
}

def rollback(error, runInBackground) {
	def manifest = null
	if (installAction == "modify")
		manifest = getInstalledManifest(pkgModify)
	else if (installAction == "uninstall")
		manifest = manifestForRollback
	else if (installAction == "update")
		manifest = manifestForRollback
	setBackgroundStatusMessage("Fatal error occurred, rolling back")
	if (installAction == "install" || installAction == "modify" || installAction == "update") {
		for (installedApp in completedActions["appInstalls"])
			uninstallApp(installedApp)
		for (installedDriver in completedActions["driverInstalls"])
			uninstallDriver(installedDriver)
		for (installedFile in completedActions["fileInstalls"])
			uninstallFile(installedFile.id, installedFile.name)
		for (installedBundle in completedActions["bundleInstalls"])
			uninstallBundle(installedBundle.name)
	}
	if (installAction == "modify" || installAction == "update") {
		for (installedApp in completedActions["appInstalls"])
			getAppByHEId(manifest, installedApp).heID = null
		for (installedDriver in completedActions["driverInstalls"])
			getDriverByHEId(manifest, installedDriver).heID = null
	}
	if (installAction == "modify" || installAction == "uninstall") {
		for (uninstalledApp in completedActions["appUninstalls"]) {
			def newHeID = installApp(uninstalledApp.source)
			def app = getAppById(manifest, uninstalledApp.id)
			if (app?.oauth)
				enableOAuth(newHeID)
			app?.heID = newHeID
		}
		for (uninstalledDriver in completedActions["driverUninstalls"]) {
			def newHeID = installDriver(uninstalledDriver.source)
			def driver = getDriverById(manifest, uninstalledDriver.id)
			driver?.heID = newHeID
		}

		for (uninstalledFile in completedActions["fileUninstalls"]) {
			def isBinary = uninstalledFile.transferType == "binary"
			def location = getItemDownloadLocation(uninstalledFile)
			def contents = isBinary ? downloadFileBinary(location) : downloadFile(location)
			def fileInstaller = isBinary ? this.&installFileBinary : this.&installFile
			if (contents == null || !fileInstaller(uninstalledFile.id, uninstalledFile.name, contents))
				log.error "Failed to restore file ${uninstalledFile.name} during rollback"
		}

		for (uninstalledBundle in completedActions["bundleUninstalls"]) {
			installBundle(uninstalledBundle.location)
		}
	}
	if (installAction == "update") {
		for (upgradedApp in completedActions["appUpgrades"]) {
			upgradeApp(upgradedApp.heID,upgradedApp.source)
		}
		for (upgradedDriver in completedActions["driverUpgrades"]) {
			upgradeDriver(upgradedDriver.heID,upgradedDriver.source)
		}
	}
	installAction = null
	completedActions = null
	manifestForRollback = null
	return triggerError("Error Occurred During Installation", "An error occurred while installing the package: ${error}.\n\nBe sure the package is not in use with devices.", runInBackground)
}

def loadSettingsFile() {
	return getJSONFile(settingsFile)
}

def installHPMManifest() {
	if (location.hpmVersion == null) {
		logDebug "Initializing HPM version"
		createLocationVariable("hpmVersion")
		sendLocationEvent(name: "hpmVersion", value: "0")
	}

	if (state.manifests[state.repositoryListingJSON.hpm.location] == null) {
		logDebug "Grabbing list of installed apps"
		if (!login()) {
			log.error "Failed to login to hub, please verify the username and password"
			return false
		}
		def appsInstalled = getAppList()

		logDebug "Installing HPM Manifest"
		def manifest = getJSONFile(state.repositoryListingJSON.hpm.location)
		if (manifest == null) {
			log.error "Error installing HPM manifest"
			return false
		}
		def appId = appsInstalled.find { i -> i.title == "Hubitat Package Manager" && i.namespace == "dcm.hpm"}?.id
		if (appId != null) {
			manifest.apps[0].heID = appId
			state.manifests[state.repositoryListingJSON.hpm.location] = manifest
			minimizeStoredManifests()
		}
		else
			log.error "Unable to get the app ID of the package manager"
	}
	else if (location.hpmVersion != null && location.hpmVersion != "0") {
		logDebug "Updating HPM version to ${location.hpmVersion} from previous upgrade"
		state.manifests[state.repositoryListingJSON.hpm.location].version = location.hpmVersion
		sendLocationEvent(name: "hpmVersion", value: "0")
	}
	return true
}

def updateRepositoryListing() {
	def addedRepositories = []
	logInfo "Refreshing repository list"
	def oldListOfRepositories = state.repositoryListingJSON.repositories
	state.repositoryListingJSON = getJSONFile(repositoryListing)		// get the Master Manifest file
	if (state.customRepositories) {
		state.customRepositories.each { r ->
			state.repositoryListingJSON.repositories << [name: r.value, location: r.key]
		}
	}
	if (installedRepositories == null) {
		def repos = [] as List
		state.repositoryListingJSON.repositories.each { it -> repos << it.location }
		app.updateSetting("installedRepositories", repos)
	}
	else {
		for (newRepo in state.repositoryListingJSON.repositories) {
			if (oldListOfRepositories.size() > 0 && !oldListOfRepositories.find { it -> it.location == newRepo.location} && !installedRepositories.contains(newRepo.location)) {
				logInfo "A new repository was added, ${newRepo.location}"
				installedRepositories << newRepo.location
				addedRepositories << newRepo.location
			}
		}
		oldListOfRepositories.removeAll(state.repositoryListingJSON.repositories)  // what's missing?
		if (oldListOfRepositories) {
			logDebug "missingRepositories: $oldListOfRepositories"
		  installedRepositories.removeAll(oldListOfRepositories.location)
		  logInfo "A repository was removed, ${oldListOfRepositories.location}"
		}

		app.updateSetting("installedRepositories", installedRepositories)
	}

	return addedRepositories
}

def copyInstalledItemsToNewManifest(srcManifest, destManifest) {
	def srcInstalledApps = srcManifest.apps?.findAll { it -> it.heID != null }
	def srcInstalledDrivers = srcManifest.drivers?.findAll { it -> it.heID != null }
	def switchedToPackageVersion = false
	if (srcManifest.version == null && destManifest.version != null)
		switchedToPackageVersion = true

	for (app in srcInstalledApps) {
		def destApp = destManifest.apps?.find { it -> it.id == app.id }
		if (destApp && destApp.heID == null)
			destApp.heID = app.heID
		if (switchedToPackageVersion) {
			destApp.remove("version")
			destApp.remove("betaVersion")
		}
	}

	for (driver in srcInstalledDrivers) {
		def destDriver = destManifest.drivers?.find { it -> it.id == driver.id }
		if (destDriver && destDriver.heID == null)
			destDriver.heID = driver.heID
		if (switchedToPackageVersion) {
			destDriver.remove("version")
			destDriver.remove("betaVersion")
		}
	}

	if (srcManifest.payPalUrl != null)
		destManifest.payPalUrl = srcManifest.payPalUrl

	if (srcManifest.gitHubUrl != null)
		destManifest.gitHubUrl = srcManifest.gitHubUrl
}

def minimizeStoredManifests() {
	for (manifest in state.manifests) {
		if (manifest.value.licenseFile != null)
			manifest.value.remove("licenseFile")
		if (manifest.value.releaseNotes != null)
			manifest.value.remove("releaseNotes")
		if (manifest.value.dateReleased != null)
			manifest.value.remove("dateReleased")
		if (manifest.value.minimumHEVersion != null)
			manifest.value.remove("minimumHEVersion")
	}
}

def downloadFileManagerFiles(manifest) {
	def files = [:]
	for (fileToInstall in manifest.files) {
		def txType = fileToInstall.transferType
		def location = getItemDownloadLocation(fileToInstall)
		setBackgroundStatusMessage("Downloading ${location}")
		def fileContents = null

		boolean isBinary = (txType == "binary")

		fileContents = isBinary  ? downloadFileBinary(location) : downloadFile(location)

		if (fileContents == null) {
			return [success:false, name: location]
		}

		files[location] = fileContents
	}
	return [success:true, files: files]
}

def findMatchingAppOrDriver(installedList, item) {
	def matchedItem = installedList.find { it -> it.title == item.name && it.namespace == item.namespace}
	if (matchedItem != null)
		return matchedItem

	if (item.alternateNames) {
		for (altName in item.alternateNames) {
			matchedItem = installedList.find { it -> it.title == altName.name && it.namespace == altName.namespace}
			if (matchedItem != null)
				return matchedItem
		}
	}
}

def shouldInstallBeta(item) {
	def betaObjects = betaObjList() ?: []
	return item.betaLocation != null && betaObjects.contains(item.name)
}

def getItemDownloadLocation(item) {
	def betaObjects = betaObjList()
		if (item.betaLocation != null && betaObjects.contains(item.name))
			return item.betaLocation 
	return item.location
}

def betaObjList() { 
	def betaObjects = (pkgBetaOn ?: []).toSet()
	def manifests = state.manifests ?: [:]

	manifests.each { _, manifest ->
		if (betaObjects.contains(manifest.packageName)) {
			[manifest.drivers, manifest.bundles, manifest.apps]
				.findAll { it }
		      	.each { it.each { betaObjects.add(it.name) } }
		}
	}
	return betaObjects.toList()
}

def getItemVersion(item) {
	if (item == null)
		return null
	if (item.beta)
		return item.betaVersion + " beta"
	return item.version
}

def deleteCustomRepository(customRepositoryIdx) {
	def customRepositoryLocations = state.customRepositories?.keySet()?.toList() ?: []
	if (customRepositoryIdx < 0 || customRepositoryIdx >= customRepositoryLocations.size()) {
		return
	}
	def customRepositoryLocation = customRepositoryLocations[customRepositoryIdx]
	state.customRepositories.remove(customRepositoryLocation)
	state.repositoryListingJSON.repositories.removeAll { it.location == customRepositoryLocation }
	installedRepositories.removeAll { it == customRepositoryLocation }
	app.updateSetting("installedRepositories", installedRepositories as List)
}

def logDebug(msg) {
	if (settings?.debugOutput != false) {
		// the execution's log stream can be torn down by the hub if a run overruns its allowed time
		try { log.debug msg } catch (ignored) { }
	}
}

def logInfo(msg) {
	if (settings?.txtEnable != false) {
		try { log.info msg } catch (ignored) { }
	}
}

// Pulls out whatever extra detail the hub's HTTP exception exposes (status code, response body), since
// ExecutorHttpResponseException's toString() alone doesn't say much beyond "status code: 500".
def describeHttpError(e) {
	def extra = []
	try { extra << "status=${e.statusCode}" } catch (ignored) { }
	try { extra << "response=${e.response?.data}" } catch (ignored) { }
	try { extra << "response=${e.getResponse()?.getData()}" } catch (ignored) { }
	return extra ? "${e} (${extra.join(', ')})" : "${e}"
}

// Persists diagnostic detail to atomicState so it survives even if the hub has already torn down
// this run's log output stream (log.* calls can silently no-op at that point).
def recordLastUpgradeError(msg) {
	try { atomicState.lastUpgradeError = "${new Date(now())}: ${msg}" } catch (ignored) { }
}

// Retries transient hub-side failures (e.g. 500s while the hub is under load) with a short backoff.
def withHttpRetry(context, maxAttempts, delayMs, Closure action) {
	def attempt = 1
	while (true) {
		try {
			return action.call()
		}
		catch (e) {
			try { log.error "${context} (attempt ${attempt}/${maxAttempts}): ${describeHttpError(e)}" } catch (ignored) { }
			recordLastUpgradeError("${context} (attempt ${attempt}/${maxAttempts}): ${describeHttpError(e)}")
			if (attempt >= maxAttempts)
				return null
			attempt++
			pauseExecution(delayMs)
		}
	}
}

def getDriverList() {
	def result = []
	if (location.hub.firmwareVersionString >= "2.3.6.126") {
		def params = [
			uri: getBaseUrl(),
			path: "/hub2/userDeviceTypes",
			headers: [
				Cookie: state.cookie
			],
		  ignoreSSLIssues: true
		  ]

		try {
			httpGet(params) { resp ->
			resp.data.each {result += [id:it.id.toString(), title:it.name, namespace:it.namespace, usedBy:it.usedBy]} 
			}
		} catch (e) {
			log.error "Error retrieving installed drivers: ${e}"
		}

	} 
	else {
		def params = [
			uri: getBaseUrl(),
			path: "/device/drivers",
			headers: [
				Cookie: state.cookie
			],
		  ignoreSSLIssues: true
		  ]

		try {
			httpGet(params) { resp ->
				for (driver in resp.data.drivers) {
					if (driver.type == "usr")
						result += [id:driver.id.toString(),title:driver.name,namespace:driver.namespace]
				}
			}
		} catch (e) {
			log.error "Error retrieving installed drivers: ${e}"
		}
	}
	return result
}

def getFormat(type, myText=""){            // Modified from @Stephack Code
	if(type == "line") return "<hr style='background-color:#1A77C9; height: 1px; border: 0;'>"
	if(type == "title") return "<h2 style='color:#1A77C9;font-weight: bold'>${myText}</h2>"
}

def displayHeader(def txt = '') {
	section (getFormat("title", "Hubitat Package Manager $txt")) {
		paragraph "<div style='color:#1A77C9;text-align:right;font-weight:small;font-size:9px;'>Developed by: DCMeglio<br/>Maintained by: CSteele<br/>Current Version: ${version()} -  ${thisCopyright}</div>"
		paragraph "\n<hr style='background-color:#1A77C9; height: 1px; border: 0;'></hr>"
	}
}

def displayFooter(){
	section() {
		paragraph getFormat("line")
		paragraph "<div style='color:#1A77C9;text-align:center;font-weight:small;font-size:11px;'>Hubitat Package Manager<br><a href='https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=7LBRPJRLJSDDN&source=url' target='_blank'><img src='https://www.paypalobjects.com/webstatic/mktg/logo/pp_cc_mark_37x23.jpg' border='0' alt='PayPal Logo'></a><br><br>Please consider donating. This app took a lot of work to make.<br>If you find it valuable, I'd certainly appreciate it!</div>"
	}
}

def hasTag(pkg, tag) {
	return pkg.tags.find {it -> it == tag} != null
}

def nonIconTagsHtml(pkg) {
	def tagsHtml = '<div style="display:table-cell;width: 100%;">'
	def i = 0
	for (tag in pkg.tags) {
		if (!state.categoriesAndTags.tags.contains(tag))
			continue
		if (i >= 5) {
			tagsHtml += "... "
			break
		}
		if (!iconTags.contains(tag)) {
			tagsHtml += "<span class='hpmPill'>${tag}</span>"
			i++
		}
	}
	if (tagsHtml != "")
		return tagsHtml + "</div>"
	return ""
}

def renderPackageButton(pkg, i) {
	def badges = ""
	if (hasTag(pkg, "ZWave"))
		badges += '<i class="material-icons he-zwave" title="Z-Wave"></i>'
	if (hasTag(pkg, "Zigbee"))
		badges += '<i class="material-icons he-zigbee" title="Zigbee"></i>'
	if (hasTag(pkg, "Matter"))
	if (hasTag(pkg, "Cloud"))
		badges += '<i class="material-icons material-icons-outlined" title="Cloud" style="font-size: 14pt">cloud</i>'
	if (hasTag(pkg, "LAN"))
		badges += '<i class="material-icons material-icons-outlined" title="LAN" style="font-size: 14pt">wifi</i>'
	if (pkg.location != '')
		href(name: "prefPkgInstallPackage${i}", title: "${pkg.name} by ${pkg.author}", required: false, page: "prefInstallChoices", description: pkg.description + " <div>"+nonIconTagsHtml(pkg) +"<div style='text-align: right;display: table-cell;width: 100%;'>" + badges + "</div></div>", params: [location: pkg.location, payPalUrl: pkg.payPalUrl])
	if (pkg.installed)
		disableHrefButton("prefPkgInstallPackage${i}")
	else if (pkg.location == '')
		brokenHrefButton("prefPkgInstallPackage${i}")
	else
		styleHrefButton("prefPkgInstallPackage${i}")
}

def addCss() {
	paragraph """<style>
		.hpmBroken::before { content: 'close' !important; font-family: 'Material Icons'; transform: none !important; color: crimson }
		.hpmNoClick::before { content: 'check_box'; font-family: 'Material Icons'; transform: none !important; color: navy }
		.hpmClick::before { content: 'file_download' !important; font-family: 'Material Icons'; transform: none !important; color: green }
		.hpmPill { display: inline-block; border: 1px solid #33b5e5; border-radius: 5px 5px; padding-left: 2px; padding-right: 2px; background-color: #33b5e5; color: white; margin-left: 2px; margin-right: 2px; }	
	</style>"""
}

def brokenHrefButton(name) {
	paragraph """<script>
		\$('button[name^="_action_href_${name}|"]').parent().css({'pointer-events': 'none'});
		\$('button[name^="_action_href_${name}|"]').addClass('hpmBroken');
	</script>"""
}

def disableHrefButton(name) {
	paragraph """<script>
		\$('button[name^="_action_href_${name}|"]').parent().css({'pointer-events': 'none'});
		\$('button[name^="_action_href_${name}|"]').addClass('hpmNoClick');
	</script>"""
}

def styleHrefButton(name) {
	paragraph """<script>
		\$('button[name^="_action_href_${name}|"]').addClass('hpmClick');
	</script>"""
}

def showHideNextButton(show) {
	if(show) paragraph "<script>\$('button[name=\"_action_next\"]').show()</script>"
	else paragraph "<script>\$('button[name=\"_action_next\"]').hide()</script>"
}

def redirectToAppInstall(appID) {
	paragraph "<script>\$('button[name=\"_action_next\"]').prop(\"onclick\", null).off(\"click\").click(function() { location.href = \"/installedapp/create/${appID}\";})</script>"
}

def performMigrations() {
	if (!state.repositoryListingJSON) {
		logDebug "Storing repository listing in state"
		state.repositoryListingJSON = getJSONFile(repositoryListing)
	}
	if (!state.manifestsHavePayPalAndGitHub) {
		logDebug "Adding GitHub and PayPal URLs to manifests..."
		for (repo in installedRepositories) {
			def repoName = getRepoName(repo)
			def fileContents = getJSONFile(repo)
			if (!fileContents) {
				setBackgroundStatusMessage("Unable to Refresh ${repoName}", "warn")
				continue
			}
			for (pkg in fileContents.packages) {
				if (state.manifests[pkg.location]) {

					if (fileContents.gitHubUrl != null)
						state.manifests[pkg.location].gitHubUrl = fileContents.gitHubUrl
					if (fileContents.payPalUrl != null)
						state.manifests[pkg.location].payPalUrl = fileContents.payPalUrl
				}
			}
		}
		state.manifestsHavePayPalAndGitHub = true
	}
	if (!settings.autoUpdateMode) {
		autoUpdateMode = "Never"
		logDebug "Migrating auto updater mode"
		if (autoUpdates && autoUpdateAll)
			autoUpdateMode = "Always"
		else if (autoUpdates && !autoUpdateAll)
			autoUpdateMode = "Include"

		app.updateSetting("autoUpdateMode", [type: "enum", value: autoUpdateMode])
		logDebug "Converted update mode to ${autoUpdateMode}"
	}
}

// Corrects a cached heID that no longer exists on the hub (e.g. the app/driver was deleted and
// reinstalled, getting a new ID, without HPM's stored manifest ever being re-synced) by looking up
// the current item list by name. Returns the input unchanged if it's still valid or no match is found.
def resolveCurrentHeID(currentList, staleHeID, itemName) {
	if (staleHeID != null && currentList.find { it.id == staleHeID.toString() })
		return staleHeID
	def match = currentList.find { it.title == itemName }
	if (match) {
		try { log.warn "heID for '${itemName}' was stale (${staleHeID}); found current heID ${match.id}, correcting" } catch (ignored) {}
		return match.id
	}
	// Not found under the stale ID or by name - it was removed from the hub outside of HPM (e.g. an
	// optional item the user deleted manually); treat as no longer installed rather than erroring.
	if (staleHeID != null) {
		try { log.warn "heID for '${itemName}' (${staleHeID}) no longer exists on the hub and no replacement was found; treating as not installed" } catch (ignored) {}
	}
	return null
}

def getAppList() {
	def result = []
	if (location.hub.firmwareVersionString >= "2.3.6.126") {
		def params = [
			uri: getBaseUrl(),
			path: "/hub2/userAppTypes",
			headers: [
				Cookie: state.cookie
			],
		    ignoreSSLIssues: true
		    ]

		try {
			httpGet(params) { resp ->
				resp.data.each {result += [id:it.id.toString(), title:it.name, namespace:it.namespace, oauth:it.oauth, usedBy:it.usedBy]} 
			}				

		} catch (e) {
			log.error "Error retrieving installed apps: ${e}"
		} 

	} else {
// Thanks to gavincampbell for the code below!
		def params = [
			uri: getBaseUrl(),
			path: "/app/list",
			textParser: true,
			headers: [
				Cookie: state.cookie
			],
		  ignoreSSLIssues: true
		]

		try {
			httpGet(params) { resp ->
				def matcherText = resp.data.text.replace("\n","").replace("\r","")
				def matcher = matcherText.findAll(/(<tr class="app-row" data-app-id="[^<>]+">.*?<\/tr>)/).each {
					def allFields = it.findAll(/(<td .*?<\/td>)/) // { match,f -> return f }
					def id = it.find(/data-app-id="([^"]+)"/) { match,i -> return i.trim() }
					def title = allFields[0].find(/title="([^"]+)/) { match,t -> return t.trim() }
					def namespace = allFields[1].find(/>([^"]+)</) { match,ns -> return ns.trim() }
					result += [id:id,title:title,namespace:namespace]
				}
			}

		} catch (e) {
			log.error "Error retrieving installed apps: ${e}"
		} 

	}
	return result
}

def getBaseUrl() {
	def scheme = sslEnabled ? "https" : "http"
	def port = sslEnabled ? "8443" : "8080"
	return "$scheme://127.0.0.1:$port"
}
