package com.headunit.launcher.ui

import com.headunit.launcher.L
import com.headunit.launcher.Place
import com.headunit.launcher.LL
import kotlin.math.roundToInt

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.ui.graphics.luminance
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.boundsInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Hotel
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.AltRoute
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.geometry.Offset
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CarCrash
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.DoNotDisturbOn
import androidx.compose.material.icons.rounded.EvStation
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.LocalParking
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocalPolice
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PriorityHigh
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Satellite
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Traffic
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Wc
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.zIndex
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.headunit.launcher.Geo
import com.headunit.launcher.NavEngine
import kotlinx.coroutines.delay
import com.headunit.launcher.PreferenceKeys

private val Teal = GmGreen
private val TealDeep = GmGreenDeep

/** The map screen. It looks the same whichever map colours are chosen; it takes the shared soft palette. */
@Composable
fun ImmersiveNav(engine: NavEngine, onSettings: () -> Unit) {
    val base = LocalVw.current
    val glass = engine.prefs.b(PreferenceKeys.GLASS, true)
    val v = remember(base, glass) { navVw(base).let { if (glass) glassVw(it) else it } }
    CompositionLocalProvider(LocalVw provides v) { FixedSides { MapScreen(engine, onSettings) } }
}

// ------------------------------------------------------------------ small building blocks

/** True for buttons inside the grouped column on the right: they sit flat in its one panel instead of each floating on its own. */
private val LocalInRail = androidx.compose.runtime.staticCompositionLocalOf { false }

@Composable
private fun ImmCircle(
    onClick: () -> Unit,
    size: Dp = 52.dp,
    active: Boolean = false,
    onLongClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(18.dp)
    Box(
        if (LocalInRail.current) {
            Modifier
                .size(size)
                .padding(4.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (active) c.accent else Color.Transparent)
                .pressClick(onLongClick, onClick)
        } else {
            Modifier
                .size(size)
                .panel(5.dp, shape, if (active) c.accent else c.surface)
                .pressClick(onLongClick, onClick)
        },
        contentAlignment = Alignment.Center,
        content = content,
    )
}

@Composable
private fun ImmIcon(
    icon: ImageVector,
    onClick: () -> Unit,
    active: Boolean = false,
    size: Dp = 52.dp,
    onLongClick: (() -> Unit)? = null,
    desc: String? = null
) {
    val c = LocalVw.current
    ImmCircle(onClick = onClick, size = size, active = active, onLongClick = onLongClick) { Icon(icon, desc, tint = if (active) Color.White else c.text, modifier = Modifier.size(size * 0.46f)) }
}

@Composable
internal fun ImmPill(text: String, onClick: () -> Unit, icon: ImageVector? = null, filled: Boolean = false) {
    val c = LocalVw.current
    val fg = if (filled) (if (c.accent.luminance() > 0.5f) Color(0xFF003258) else Color.White) else c.text
    Row(
        Modifier.height(48.dp).panel(6.dp, RoundedCornerShape(24.dp), if (filled) c.accent else c.surface)
            .pressClick(onClick).padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (icon != null) Icon(icon, null, tint = fg, modifier = Modifier.size(22.dp))
        Text(text, color = fg, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, softWrap = false)
    }
}

@Composable
internal fun ImmStat(value: String, label: String, color: Color, compact: Boolean = false) {
    val c = LocalVw.current
    Column {
        Text(value, color = color, fontSize = if (compact) 19.sp else 23.sp, fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
        Text(label, color = c.sub, fontSize = if (compact) 11.sp else 12.sp, maxLines = 1, softWrap = false)
    }
}

private class TileSpec(val icon: ImageVector, val label: String, val tint: Color, val onClick: () -> Unit)

@Composable
private fun SheetHeading(text: String) {
    Text(text.uppercase(), color = LocalVw.current.sub, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, modifier = Modifier.padding(top = 10.dp, bottom = 2.dp))
}

// ------------------------------------------------------------------ the screen

@Composable
private fun MapScreen(engine: NavEngine, onSettings: () -> Unit) {
    val c = LocalVw.current
    val shareEta = rememberShareEta(engine)
    var q by rememberSaveable { mutableStateOf("") }
    var sheet by remember { mutableStateOf(false) }
    var soundSheet by remember { mutableStateOf(false) }
    // voice: "take me to…", "share my ETA", "avoid this road", "mute"… anything else is searched for
    val voice = rememberVoiceInput(L.t("Say a destination or a command")) { said ->
        when (val r = engine.handleVoice(said)) {
            null -> { q = said; engine.search(said) }
            "share" -> shareEta()
            "" -> {}
            else -> if (r.startsWith("search:")) { val w = r.removePrefix("search:"); q = w; engine.search(w) }
        }
    }
    val typingLocked by remember { derivedStateOf { (engine.fix?.speed ?: 0.0) > 3.0 && engine.prefs.b(PreferenceKeys.DRIVELOCK, true) } }
    val focus = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    var searchFocused by remember { mutableStateOf(false) }
    val routing = engine.route != null && !engine.previewing
    val previewing = engine.previewing
    val searchActive = (q.isNotEmpty() || engine.results.isNotEmpty() || searchFocused) && !routing && !previewing

    fun dismissSearch() {
        q = ""
        engine.results = emptyList()
        searchFocused = false
        try { focusManager.clearFocus() } catch (_: Exception) {}
    }

    LaunchedEffect(q) {
        if (q.length >= 3) { delay(500); engine.search(q) } else if (q.isEmpty()) engine.results = emptyList()
    }
    // text shared from another app goes into the search box
    LaunchedEffect(engine.externalQuery) { engine.externalQuery?.let { q = it; engine.externalQuery = null; searchFocused = true } }
    BackHandler(enabled = sheet || soundSheet) { sheet = false; soundSheet = false }
    BackHandler(enabled = engine.altListOpen && !sheet && !soundSheet) { engine.closeAlternatives() }
    BackHandler(enabled = searchActive && !sheet && !soundSheet) { dismissSearch() }
    val simple by remember { derivedStateOf { engine.driving && engine.prefs.b(PreferenceKeys.DRIVESIMPLE, true) } }

    androidx.compose.foundation.layout.BoxWithConstraints(Modifier.fillMaxSize()) {
        if (searchActive) {
            Box(
                Modifier
                    .fillMaxSize()
                    .zIndex(5f)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { dismissSearch() }
                    )
            )
        }
        // portrait (or any narrow window): cards use the full width, the round buttons stack down the right-hand side,
        // and your speed and the re-centre button sit just above the trip card instead of beside it
        val narrow = maxWidth < 720.dp
        val dens = androidx.compose.ui.platform.LocalDensity.current
        var tripPx by remember { mutableStateOf(0) }
        // where the speedometer starts (in pixels), so zoom only moves beside the panel when it would really touch it
        var speedTopPx by remember { mutableStateOf(-1) }
        // the map buttons' width down the speed's side (for the speed display set to Middle or Top, which sits just inside them)
        var buttonsWPx by remember { mutableStateOf(0) }
        var navCardBottomPx by remember { mutableStateOf(0) }
        val navCardBottomDp = with(dens) { navCardBottomPx.toDp() }
        // Settings > Screen & sizes > Speed position: bottom (as it always was), middle or top of the side away from the cards.
        // Top falls back to middle on narrow screens, where the turn card spans the top
        val speedPos = engine.prefs.s(PreferenceKeys.SPEED_POS, "bottom").let { if (it == "top" && narrow) "middle" else it }
            .let { if (!narrow && (engine.prefs.s(PreferenceKeys.SPEED_SIDE, "auto") != "auto") && ((engine.prefs.s(PreferenceKeys.SPEED_SIDE, "auto") == "left") != engine.layoutMirrored)) "bottom" else it }
        val tripH = with(dens) { tripPx.toDp() }
        val screenH = maxHeight
        LaunchedEffect(narrow, tripPx, screenH) { engine.bottomCover = if (narrow && tripPx > 0) (tripH / screenH).coerceIn(0f, 0.5f).toDouble() else 0.0 }
        // left-hand drive: everything swaps sides (cards on the right, round buttons on the left). Settings > Screen and sizes >
        // Card positions can put the turn card (and with it the buttons, on the other side) on either side whatever you drive
        val mir = engine.layoutMirrored
        // where the trip card and speedometer go (Card positions): "left", "right" (or "centre" for the trip card), on a wide screen
        val tripAt = if (narrow) "" else engine.prefs.s(PreferenceKeys.TRIP_POS, "auto").let { if (it == "auto") (if (mir) "right" else "left") else it }
        val speedAt = engine.prefs.s(PreferenceKeys.SPEED_SIDE, "auto").let { if (narrow || it == "auto") (if (mir) "left" else "right") else it }
        // the speed on the cards' side can only be at the bottom (the turn card has the top)
        val speedOnCardSide = (speedAt == "left") != mir
        // Settings > sizes > map buttons: scales the button column on the right
        val mainButtonScale = engine.prefs.i(PreferenceKeys.MAIN_BUTTON_SIZE, 100).coerceIn(70, 150) / 100f
        val narrowEndPadding by animateDpAsState(
            targetValue = if (routing || searchActive) 0.dp else (52.dp * mainButtonScale + 10.dp),
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            ),
            label = "searchEndPadding"
        )
        fun side(a: Alignment): Alignment = if (!mir) a else when (a) {
            Alignment.TopStart -> Alignment.TopEnd; Alignment.TopEnd -> Alignment.TopStart
            Alignment.CenterStart -> Alignment.CenterEnd; Alignment.CenterEnd -> Alignment.CenterStart
            Alignment.BottomStart -> Alignment.BottomEnd; Alignment.BottomEnd -> Alignment.BottomStart
            else -> a
        }
        // padding on the "outer" (screen edge) and "inner" sides, swapped when mirrored
        fun Modifier.sides(start: androidx.compose.ui.unit.Dp = 0.dp, end: androidx.compose.ui.unit.Dp = 0.dp, top: androidx.compose.ui.unit.Dp = 0.dp, bottom: androidx.compose.ui.unit.Dp = 0.dp) =
            if (mir) padding(start = end.coerceAtLeast(0.dp), end = start.coerceAtLeast(0.dp), top = top.coerceAtLeast(0.dp), bottom = bottom.coerceAtLeast(0.dp))
            else padding(start = start.coerceAtLeast(0.dp), end = end.coerceAtLeast(0.dp), top = top.coerceAtLeast(0.dp), bottom = bottom.coerceAtLeast(0.dp))
        // ---- top left: search while idle; the turn card and its companions while navigating
        // the panels' outlines (as parts of the screen) go to the camera, so your arrow is moved clear of whatever is beside it
        val boxW = constraints.maxWidth.toFloat().coerceAtLeast(1f); val boxH = constraints.maxHeight.toFloat().coerceAtLeast(1f)
        fun report(i: Int, r: androidx.compose.ui.geometry.Rect) { engine.setPanel(i, r.left / boxW, r.top / boxH, r.right / boxW, r.bottom / boxH) }
        // the "all locations" panel sits in the same corner and lets the map show through, so the search and its results step aside while it's open
        if (engine.chain == null && !engine.chainBusy) Column(
            Modifier
                .align(side(Alignment.TopStart))
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp,
                    bottom = 10.dp
                )
                .then(if (narrow) Modifier.fillMaxWidth().sides(end = narrowEndPadding) else Modifier.width(if (searchActive) 440.dp else 380.dp))
                .onGloballyPositioned { report(0, it.boundsInParent()); navCardBottomPx = it.boundsInParent().bottom.toInt() }
                .zIndex(if (searchActive) 10f else if (engine.itineraryOpen) 2f else 0f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // every block slides and fades in and out instead of popping, so the screen changes feel like one piece
            AnimatedVisibility(!routing && !previewing, enter = fadeIn(tween(220)) + androidx.compose.animation.expandVertically(tween(260)), exit = fadeOut(tween(160)) + androidx.compose.animation.shrinkVertically(tween(220))) {
              Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ImmSearch(
                    engine = engine,
                    q = q,
                    onQ = { q = it },
                    locked = typingLocked,
                    focus = focus,
                    searchActive = searchActive,
                    onSearchActiveChange = { searchFocused = it },
                    onDismissSearch = { dismissSearch() },
                    voice = voice
                )
                engine.phoneDest?.let { pd -> PhoneDestCard(engine, pd) }
                val showResults = searchActive && engine.results.isNotEmpty()
                AnimatedVisibility(
                    visible = showResults,
                    enter = fadeIn(tween(180)) + androidx.compose.animation.expandVertically(spring(Spring.DampingRatioLowBouncy, Spring.StiffnessMediumLow)),
                    exit = fadeOut(tween(120)) + androidx.compose.animation.shrinkVertically(tween(180))
                ) {
                    ImmResults(engine, q) { dismissSearch() }
                }
                val showSuggestions = searchActive && q.isEmpty()
                AnimatedVisibility(
                    visible = showSuggestions,
                    enter = fadeIn(tween(180)) + androidx.compose.animation.expandVertically(spring(Spring.DampingRatioLowBouncy, Spring.StiffnessMediumLow)),
                    exit = fadeOut(tween(120)) + androidx.compose.animation.shrinkVertically(tween(180))
                ) {
                    ImmSuggestions(
                        engine = engine,
                        onQuery = { newQ -> q = newQ; engine.search(newQ) },
                        onPick = { dismissSearch() }
                    )
                }
                AnimatedVisibility(!searchActive && engine.nearbyKind == null, enter = fadeIn(tween(220)) + androidx.compose.animation.expandVertically(tween(260)), exit = fadeOut(tween(140)) + androidx.compose.animation.shrinkVertically(tween(200))) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        // your places (Home, Work...) always stay under the search bar; while you drive with no route, the suggestion and
                        // resume cards stay too and the rest folds away
                        val cruising = engine.cruising
                        ImmChips(engine) {
                            try {
                                searchFocused = true
                                focus.requestFocus()
                            } catch (_: Exception) {}
                        }
                        AnimatedVisibility(!cruising, enter = fadeIn(tween(220)) + androidx.compose.animation.expandVertically(tween(260)), exit = fadeOut(tween(140)) + androidx.compose.animation.shrinkVertically(tween(200))) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                PlannedCard(engine)
                                AppUpdateCard(engine)
                                // newer map data first; the "it's getting old" reminder only when there's nothing newer to offer
                                if (engine.dataUpdates.isNotEmpty()) DataUpdateCard(engine) else PackAgeCard(engine)
                            }
                        }
                        ImmQuick(engine, showSaved = !cruising)
                    }
                }
              }
            }
            if (routing && engine.arrival == null) {
                if (engine.results.isNotEmpty()) ImmResults(engine, q) { q = "" }
                else {
                    val curTurn = engine.turn
                    val lastTurn = remember { mutableStateOf(curTurn) }
                    if (curTurn != null) lastTurn.value = curTurn
                    AnimatedVisibility(curTurn != null, enter = fadeIn(tween(240)) + androidx.compose.animation.slideInVertically(tween(300)) { -it / 4 }, exit = fadeOut(tween(160))) {
                        lastTurn.value?.let { t ->
                            if (engine.itineraryOpen) {
                                val itineraryDensity = LocalDensity.current
                                val itineraryScale = engine.prefs.i(PreferenceKeys.MAIN_CARD_SIZE, 100).coerceIn(70, 150) / 100f
                                CompositionLocalProvider(LocalDensity provides Density(itineraryDensity.density * itineraryScale, itineraryDensity.fontScale)) { ItineraryCard(engine) }
                            } else {
                                val turnDensity = LocalDensity.current
                                val cardSize = engine.prefs.i(PreferenceKeys.MAIN_CARD_SIZE, 100).coerceIn(70, 150) / 100f
                                CompositionLocalProvider(LocalDensity provides Density(turnDensity.density * cardSize, turnDensity.fontScale)) {
                                    ImmTurnCard(engine, t)
                                }
                            }
                        }
                    }
                    engine.advice?.let { AdvicePill(it) }
                    LorryWarnCard(engine)
                    JunctionCloseup(engine)
                    AvgSpeedCard(engine)
                    ServicesCard(engine)
                }
            }
            if (engine.nearbyKind != null && (!previewing || engine.stopMode)) NearbyCard(engine)
        }

        // ---- right side: the map buttons grouped in one panel at the top, zoom under it, and Settings beside it
        if (!previewing && !searchActive) {
            val buttonBaseDensity = LocalDensity.current
            val showSettings = !routing
            // MD3 Expressive Connected Button Group: Settings (when cruising), Compass, Layers, Sound
            val railItems = ArrayList<@Composable () -> Unit>()
            if (showSettings) {
                railItems.add(@Composable {
                    ImmIcon(
                        Icons.Rounded.Settings,
                        onClick = { sheet = false; soundSheet = false; onSettings() },
                        active = false,
                        desc = L.t("Settings")
                    )
                })
            }
            val showNavDetails = !routing || !engine.following
            if (showNavDetails) {
                railItems.add(@Composable { ImmCompass(engine) })
                railItems.add(@Composable { ImmIcon(Icons.Rounded.Layers, { sheet = !sheet; if (sheet) soundSheet = false }, active = sheet, desc = L.t("Map options")) })
                // Quick sound control: tap cycles All/Alerts/Mute, long-press opens sound sheet
                railItems.add(@Composable {
                    val soundTint = when (engine.soundMode) {
                        0 -> c.text
                        1 -> Color(0xFFF29900)
                        else -> Bad
                    }
                    ImmCircle(
                        onClick = { engine.cycleSound() },
                        onLongClick = { soundSheet = !soundSheet; if (soundSheet) sheet = false },
                        size = 52.dp,
                        active = soundSheet
                    ) {
                        Icon(soundIcon(engine.soundMode), L.t("Sound"), tint = if (soundSheet) Color.White else soundTint, modifier = Modifier.size(24.dp))
                    }
                })
            }
            // the demo drive: play to start it; while it plays, its speed (tap for 1x / 2x / 4x), skip to the next turn, and stop
            if (engine.simMode != 0) {
                railItems.add(@Composable {
                    ImmCircle({ engine.cycleSimSpeed() }, 52.dp, true) { Text("${engine.simMode}×", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold) }
                })
                railItems.add(@Composable { ImmIcon(Icons.Rounded.SkipNext, { engine.skipTurn() }, desc = L.t("Skip to the next turn")) })
                railItems.add(@Composable { ImmIcon(Icons.Rounded.Stop, { engine.stopSim() }, desc = L.t("End demo")) })
            } else if (!simple && engine.prefs.b(PreferenceKeys.DEMO, false)) railItems.add(@Composable { ImmIcon(Icons.Rounded.PlayArrow, { engine.cycleSim() }, desc = L.t("Demo drive")) })
            // zoom: hidden while the map is following you on the move (it zooms itself); back as soon as you touch or zoom the map, or
            // whenever you're stopped. (A little hysteresis on the speed, so it doesn't flicker at walking pace.)
            var stopped by remember { mutableStateOf(true) }
            val spNow = engine.fix?.speed ?: 0.0
            androidx.compose.runtime.SideEffect { if (spNow > 3.0) stopped = false else if (spNow < 1.0) stopped = true }
            val showZoom = if (routing) !engine.following else (stopped || !engine.following || kotlin.math.abs(engine.zoomOffset) > 0.01)
            val unit = 52.dp * mainButtonScale
            // the top of the speedometer (measured; a fair guess until it has been laid out)
            val speedTop = if (speedPos != "bottom") maxHeight else if (speedTopPx >= 0) with(dens) { speedTopPx.toDp() } else maxHeight - 190.dp
            val top = 16.dp * mainButtonScale
            val zoomH = (2 * 52 + 1).dp * mainButtonScale
            val railH = unit * railItems.size
            val zoomUnder = narrow || top + railH + 10.dp * mainButtonScale + zoomH + 8.dp <= speedTop
            val perCol = ((speedTop - top - 8.dp) / unit).toInt().coerceAtLeast(3)
            val chunks = if (narrow || railItems.size <= perCol) listOf(railItems.toList()) else railItems.chunked(perCol)
            CompositionLocalProvider(LocalDensity provides Density(buttonBaseDensity.density * mainButtonScale, buttonBaseDensity.fontScale)) {
                val rail: @Composable (List<@Composable () -> Unit>) -> Unit = { part ->
                    Column(
                        Modifier
                            .shadow(
                                elevation = 4.dp,
                                shape = RoundedCornerShape(26.dp),
                                ambientColor = Color.Black.copy(alpha = 0.12f),
                                spotColor = Color.Black.copy(alpha = 0.18f)
                            )
                            .clip(RoundedCornerShape(26.dp))
                            .background(c.surface)
                            .border(1.dp, c.line.copy(alpha = 0.5f), RoundedCornerShape(26.dp)),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CompositionLocalProvider(LocalInRail provides true) {
                            part.forEachIndexed { idx, item ->
                                if (idx > 0) Box(Modifier.width(26.dp).height(1.dp).background(c.line.copy(alpha = 0.5f)))
                                item()
                            }
                        }
                    }
                }
                val zoom: @Composable () -> Unit = {
                    AnimatedVisibility(showZoom, enter = fadeIn(tween(200)) + androidx.compose.animation.expandVertically(tween(220)), exit = fadeOut(tween(250)) + androidx.compose.animation.shrinkVertically(tween(260))) {
                        Column(
                            Modifier
                                .shadow(
                                    elevation = 4.dp,
                                    shape = RoundedCornerShape(26.dp),
                                    ambientColor = Color.Black.copy(alpha = 0.12f),
                                    spotColor = Color.Black.copy(alpha = 0.18f)
                                )
                                .clip(RoundedCornerShape(26.dp))
                                .background(c.surface)
                                .border(1.dp, c.line.copy(alpha = 0.5f), RoundedCornerShape(26.dp)),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CompositionLocalProvider(LocalInRail provides true) {
                                Box(
                                    Modifier
                                        .size(52.dp)
                                        .padding(4.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .pressClick { engine.zoom(1.0) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.Add, L.t("Zoom in"), tint = c.text, modifier = Modifier.size(24.dp))
                                }
                                Box(Modifier.width(26.dp).height(1.dp).background(c.line.copy(alpha = 0.5f)))
                                Box(
                                    Modifier
                                        .size(52.dp)
                                        .padding(4.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .pressClick { engine.zoom(-1.0) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.Remove, L.t("Zoom out"), tint = c.text, modifier = Modifier.size(24.dp))
                                }
                            }
                        }
                    }
                }
                // the panel against the screen edge with zoom under it (or beside it), in as many columns as it needs
                val panelAndZoom: @Composable () -> Unit = {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                        val parts = if (mir) chunks else chunks.asReversed()
                        if (!zoomUnder && !mir) zoom()
                        for ((i, part) in parts.withIndex()) {
                            // zoom goes under the column that's against the screen edge
                            val edge = if (mir) i == 0 else i == parts.size - 1
                            if (edge && zoomUnder) Column(verticalArrangement = Arrangement.spacedBy(10.dp), horizontalAlignment = Alignment.CenterHorizontally) { rail(part); zoom() }
                            else rail(part)
                        }
                        if (!zoomUnder && mir) zoom()
                    }
                }
                val railPaddingTop = if (routing && narrow && navCardBottomDp > 0.dp) navCardBottomDp + 10.dp else 16.dp
                Box(
                    Modifier
                        .align(side(Alignment.TopEnd))
                        .padding(start = 16.dp, end = 16.dp, top = railPaddingTop, bottom = 16.dp)
                        .onGloballyPositioned { report(2, it.boundsInParent()); buttonsWPx = it.size.width }
                ) {
                    panelAndZoom()
                }
            }
        } else androidx.compose.runtime.SideEffect { engine.setPanel(2, 0f, 0f, 0f, 0f); if (buttonsWPx != 0) buttonsWPx = 0 }

        // ---- "See all locations": the branches in a panel down the driver's side (over the search), the map beside it
        if (engine.chain != null || engine.chainBusy) {
            ChainPanel(engine, Modifier.align(side(Alignment.TopStart)).zIndex(6f).padding(16.dp)
                .then(if (narrow) Modifier.fillMaxWidth().heightIn(max = maxHeight * 0.5f) else Modifier.width(420.dp).fillMaxHeight()))
            if (engine.chainMoved || (engine.chainBusy && engine.chain != null))
                ChainSearchHere(engine, Modifier.align(if (narrow) Alignment.BottomCenter else Alignment.TopCenter).zIndex(6f)
                    .padding(top = 18.dp, bottom = 110.dp).then(if (narrow) Modifier else Modifier.sides(start = 440.dp)))
        }

        // ---- What's here (holding on the map): the road, its limit and the area, with Go / Add as a stop
        engine.here?.let { h ->
            // above everything else, so the route options (which reach up this far on a phone) can't cover its buttons
            Box(Modifier.align(Alignment.BottomCenter).zIndex(8f).padding(bottom = 16.dp)) { HereCardView(engine, h) }
        }

        // ---- speed limit and speedometer: bottom right, or bottom left when mirrored for left-hand drive (the cards are on the
        // right then; keeping the speed on the right too put it under the turn card on shorter screens)
        val besideButtons = with(dens) { buttonsWPx.toDp() } + 26.dp
        // (Card positions: on the other side if chosen, and lifted above the trip card when they share a corner)
        val speedShareTrip = !narrow && tripPx > 0 && tripAt == speedAt
        val showBottomRoadPill = !routing && !previewing && engine.here == null && engine.arrival == null && !engine.deadReckoning && engine.roadNow.isNotBlank() && engine.prefs.b(PreferenceKeys.CRUISE, true)
        val showRecenter = !previewing && (!engine.following || kotlin.math.abs(engine.zoomOffset) > 0.01) && engine.arrival == null
        val speedOnRight = if (speedOnCardSide) speedAt == "right" else (!mir && speedPos == "bottom")
        val speedEndPad by animateDpAsState(
            targetValue = if (speedOnRight && showRecenter) (16.dp + 56.dp + 10.dp) else 16.dp,
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
            label = "speedEndPad"
        )
        val speedBottomPad by animateDpAsState(
            targetValue = when {
                speedShareTrip -> tripH + 8.dp
                narrow && tripPx > 0 -> tripH + 4.dp
                showBottomRoadPill -> 76.dp
                else -> 16.dp
            },
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
            label = "speedBottomPad"
        )
        if (!previewing && !searchActive && !engine.altListOpen && engine.here == null && engine.arrival == null) Box(
            when {
                speedOnCardSide -> Modifier.align(if (speedAt == "left") Alignment.BottomStart else Alignment.BottomEnd)
                    .padding(start = 16.dp, end = speedEndPad, bottom = speedBottomPad)
                speedPos == "top" -> Modifier.align(side(Alignment.TopEnd)).sides(end = besideButtons, top = 16.dp)
                speedPos == "middle" -> Modifier.align(side(Alignment.CenterEnd)).sides(end = besideButtons)
                else -> Modifier.align(side(Alignment.BottomEnd)).sides(end = speedEndPad, bottom = speedBottomPad)
            }
                .onGloballyPositioned { val t = it.boundsInParent().top.toInt(); if (it.size.height > 0 && t != speedTopPx) speedTopPx = t }
        ) {
            val baseSpeedDensity = LocalDensity.current
            // (sized by Settings > Screen & sizes > Speed limit and speedometer size, inside ImmSpeed)
            val speedSize = 1f
            CompositionLocalProvider(LocalDensity provides Density(baseSpeedDensity.density * speedSize, baseSpeedDensity.fontScale)) { ImmSpeed(engine) }
        }

        // ---- bottom left: hazards and the trip card, or docked Other routes sheet (not while the "all locations" / add-a-stop panel is open)
        if (!previewing && !searchActive && engine.arrival == null && engine.chain == null && !engine.chainBusy) {
            val tripBaseDensity = LocalDensity.current
            val tripCardScale = engine.prefs.i(PreferenceKeys.MAIN_CARD_SIZE, 100).coerceIn(70, 150) / 100f
            val tripAlign = when (tripAt) { "centre" -> Alignment.BottomCenter; "right" -> Alignment.BottomEnd; "left" -> Alignment.BottomStart; else -> side(Alignment.BottomStart) }
            Box(Modifier.align(if (narrow) Alignment.BottomCenter else tripAlign).then(if (narrow) Modifier.fillMaxWidth() else Modifier).onSizeChanged { tripPx = it.height }
                .onGloballyPositioned { report(1, it.boundsInParent()) }) {
                CompositionLocalProvider(LocalDensity provides Density(tripBaseDensity.density * tripCardScale, tripBaseDensity.fontScale)) {
                    AnimatedContent(
                        targetState = engine.altListOpen && engine.route != null,
                        transitionSpec = {
                            (slideInVertically(
                                initialOffsetY = { it / 3 },
                                animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow)
                            ) + fadeIn(tween(180))) togetherWith
                                (slideOutVertically(targetOffsetY = { it / 3 }, animationSpec = tween(150)) + fadeOut(tween(130)))
                        },
                        label = "bottomTripOrRoutes"
                    ) { showAlts ->
                        if (showAlts) {
                            RoutesBox(
                                engine = engine,
                                narrow = narrow,
                                alignEnd = if (narrow || tripAt.isEmpty()) mir else tripAt == "right",
                                centred = tripAt == "centre"
                            )
                        } else {
                            TripArea(
                                engine,
                                shareEta,
                                narrow,
                                voice,
                                alignEnd = if (narrow || tripAt.isEmpty()) mir else tripAt == "right",
                                centred = tripAt == "centre",
                                onSoundSheet = { soundSheet = !soundSheet; if (soundSheet) sheet = false }
                            )
                        }
                    }
                }
            }
        }
        else androidx.compose.runtime.SideEffect { if (tripPx != 0) tripPx = 0; engine.setPanel(1, 0f, 0f, 0f, 0f) }

        // ---- bottom right: re-centre once you have panned away, or zoomed in / out with the buttons (it puts the zoom back to automatic)
        AnimatedVisibility(
            showRecenter,
            modifier = Modifier.align(Alignment.BottomEnd).padding(end = 16.dp, bottom = speedBottomPad),
            enter = fadeIn(tween(200)) + androidx.compose.animation.scaleIn(tween(220), initialScale = 0.85f),
            exit = fadeOut(tween(150)) + androidx.compose.animation.scaleOut(tween(150), targetScale = 0.9f),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                // zoomed with + and - while following you, with no route: keep this as your normal zoom
                if (!routing && engine.following && kotlin.math.abs(engine.zoomOffset) > 0.01) {
                    ExtendedFloatingActionButton(
                        onClick = { engine.saveZoomAsDefault() },
                        shape = ExpressiveShapes.medium,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp, pressedElevation = 6.dp),
                        icon = { Icon(Icons.Rounded.ZoomIn, contentDescription = null, modifier = Modifier.size(22.dp)) },
                        text = { Text(L.t("Make this my default"), fontSize = 15.sp, fontWeight = FontWeight.SemiBold) }
                    )
                }
                FloatingActionButton(
                    onClick = { engine.recenter(byUser = true) },
                    modifier = Modifier.size(56.dp),
                    shape = ExpressiveShapes.medium,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp, pressedElevation = 6.dp)
                ) {
                    Icon(Icons.Rounded.MyLocation, contentDescription = L.t("Re-centre"), modifier = Modifier.size(24.dp))
                }
            }
        }

        // ---- the traffic view while you're stopped (it goes back by itself when you move off, or tap it). It sits at the top,
        // in the gap between the turn card and the map buttons, when it fits there; otherwise just above the trip card
        var trafficPillWPx by remember { mutableStateOf(0) }
        val trafficPillW = with(dens) { trafficPillWPx.toDp() }
        val topLeftEdge = 16.dp + 380.dp + 12.dp
        val topRightEdge = with(dens) { buttonsWPx.toDp() } + 16.dp + 12.dp + (if (speedPos == "top") 110.dp else 0.dp)
        val topGap = maxWidth - topLeftEdge - topRightEdge
        val trafficOnTop = !narrow && trafficPillWPx > 0 && trafficPillW <= topGap
        val trafficMod = when {
            trafficOnTop -> Modifier.align(side(Alignment.TopStart)).sides(start = topLeftEdge + (topGap - trafficPillW) / 2, top = 16.dp)
            tripPx > 0 && !narrow -> Modifier.align(side(Alignment.BottomStart)).sides(start = 16.dp, bottom = tripH + 10.dp)
            else -> Modifier.align(Alignment.BottomCenter).padding(bottom = if (tripPx > 0) tripH + 96.dp else 104.dp)
        }
        AnimatedVisibility(engine.stoppedOverview && !previewing && !engine.altListOpen && engine.following, modifier = trafficMod,
            enter = fadeIn(tween(300)), exit = fadeOut(tween(250))) {
            Row(Modifier.onSizeChanged { if (it.width > 0) trafficPillWPx = it.width }.panel(6.dp, RoundedCornerShape(20.dp), c.surface).pressClick { engine.dismissStoppedOverview() }.padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Traffic, null, tint = c.accent, modifier = Modifier.size(18.dp))
                Text(L.t("Traffic round you · back when you move"), color = c.text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
                Icon(Icons.Rounded.Close, L.t("Close"), tint = c.sub, modifier = Modifier.padding(start = 8.dp).size(16.dp))
            }
        }

        // "Start from here" (#88): where routes are being planned from, until ✕ (or you set off with a GPS fix). Same spot as the
        // traffic pill (never shown together)
        val sf = engine.startFrom
        AnimatedVisibility(sf != null && !engine.stoppedOverview, modifier = trafficMod, enter = fadeIn(tween(300)), exit = fadeOut(tween(250))) {
            Row(Modifier.onSizeChanged { if (it.width > 0) trafficPillWPx = it.width }.panel(6.dp, RoundedCornerShape(20.dp), c.surface).pressClick { engine.clearStartFrom() }.padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.MyLocation, null, tint = c.accent, modifier = Modifier.size(18.dp))
                Text(L.t("Starting from {0}", sf?.name ?: ""), color = c.text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, modifier = Modifier.padding(start = 8.dp).widthIn(max = 280.dp))
                Icon(Icons.Rounded.Close, L.t("Close"), tint = c.sub, modifier = Modifier.padding(start = 8.dp).size(16.dp))
            }
        }

        if (previewing) RoutePreview(engine)
        // the arrival moment: the summary slides up from the bottom while the camera swoops down to the destination
        val curArr = engine.arrival
        val lastArr = remember { mutableStateOf(curArr) }
        if (curArr != null) lastArr.value = curArr
        AnimatedVisibility(
            visible = curArr != null,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp),
            enter = androidx.compose.animation.slideInVertically(androidx.compose.animation.core.tween(520)) { it } + fadeIn(),
            exit = androidx.compose.animation.slideOutVertically { it } + fadeOut(),
        ) { lastArr.value?.let { a -> ArrivalCard(engine, a) } }

        engine.faster?.let { fr ->
            Row(
                Modifier.align(Alignment.BottomCenter).padding(start = 16.dp, end = 16.dp, bottom = if (narrow) tripH + 10.dp else 84.dp).widthIn(max = 540.dp).panel(10.dp, RoundedCornerShape(24.dp), c.surface).padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(Modifier.size(44.dp).clip(CircleShape).background(Good.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) { Icon(Icons.Rounded.Route, null, tint = Good, modifier = Modifier.size(24.dp)) }
                Column {
                    Text(L.t("Faster route found"), color = c.text, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(L.t("Saves about {0} min", fr.savedMin), color = Good, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
                ImmPill(L.t("Switch"), { engine.acceptFaster() }, filled = true)
                ImmPill(L.t("Keep"), { engine.dismissFaster() })
            }
        }

        val busyAlign = if (routing) Alignment.BottomCenter else Alignment.TopCenter
        val busyPaddingBottom = if (routing) 135.dp else 0.dp
        val busyPaddingTop = if (routing) 0.dp else 22.dp
        AnimatedVisibility(
            engine.busy,
            modifier = Modifier.align(busyAlign).padding(top = busyPaddingTop, bottom = busyPaddingBottom),
            enter = fadeIn(tween(160)) + androidx.compose.animation.scaleIn(tween(200), initialScale = 0.7f),
            exit = fadeOut(tween(160))
        ) {
            Box(Modifier.size(44.dp).shadow(6.dp, CircleShape).clip(CircleShape).background(c.surface).border(1.dp, c.line.copy(alpha = 0.5f), CircleShape), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(Modifier.size(24.dp), color = c.accent, strokeWidth = 3.dp)
            }
        }

        // ---- the options sheet slides in from the bottom on phones, and from the side on wide screens; tapping the scrim closes it
        if (sheet && !previewing) Box(
            Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.35f))
                .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { sheet = false },
        )
        AnimatedVisibility(
            visible = sheet && !previewing,
            modifier = if (narrow) Modifier.align(Alignment.BottomCenter) else Modifier.align(side(Alignment.CenterEnd)),
            enter = if (narrow) {
                slideInVertically(initialOffsetY = { it }, animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow)) + fadeIn()
            } else {
                slideInHorizontally(initialOffsetX = { if (mir) -it else it }) + fadeIn()
            },
            exit = if (narrow) {
                slideOutVertically(targetOffsetY = { it }) + fadeOut()
            } else {
                slideOutHorizontally(targetOffsetX = { if (mir) -it else it }) + fadeOut()
            },
        ) {
            OptionsSheet(
                engine = engine,
                shareEta = shareEta,
                narrow = narrow,
                wide = !narrow && maxWidth >= 860.dp && maxHeight < maxWidth,
                onSettings = { sheet = false; onSettings() },
                voice = voice
            ) { sheet = false }
        }

        // ---- the sound sheet slides in from the bottom on phones, and from the side on wide screens; tapping the scrim closes it
        if (soundSheet && !previewing) Box(
            Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.35f))
                .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { soundSheet = false },
        )
        AnimatedVisibility(
            visible = soundSheet && !previewing,
            modifier = if (narrow) Modifier.align(Alignment.BottomCenter) else Modifier.align(side(Alignment.CenterEnd)),
            enter = if (narrow) {
                slideInVertically(initialOffsetY = { it }, animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow)) + fadeIn()
            } else {
                slideInHorizontally(initialOffsetX = { if (mir) -it else it }) + fadeIn()
            },
            exit = if (narrow) {
                slideOutVertically(targetOffsetY = { it }) + fadeOut()
            } else {
                slideOutHorizontally(targetOffsetX = { if (mir) -it else it }) + fadeOut()
            },
        ) {
            SoundQuickSheet(
                engine = engine,
                narrow = narrow,
                onSettings = { soundSheet = false; onSettings() }
            ) { soundSheet = false }
        }
        if (engine.stopsEditor) StopsDialog(engine, onClose = { engine.stopsEditor = false })
    }
}

private data class ButtonGroupItem(
    val icon: ImageVector,
    val label: String,
)

/** MD3 Expressive connected button group with dynamic corner morphing and tonal fill. */
@Composable
private fun ExpressiveConnectedButtonGroup(
    items: List<ButtonGroupItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = LocalVw.current
    val count = items.size
    Row(
        modifier = modifier.fillMaxWidth().height(44.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { i, item ->
            val isSel = i == selectedIndex
            val startCorner by animateDpAsState(
                targetValue = if (isSel || i == 0) 22.dp else 6.dp,
                animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)
            )
            val endCorner by animateDpAsState(
                targetValue = if (isSel || i == count - 1) 22.dp else 6.dp,
                animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)
            )
            val shape = RoundedCornerShape(
                topStart = startCorner,
                bottomStart = startCorner,
                topEnd = endCorner,
                bottomEnd = endCorner
            )

            val bgColor by animateColorAsState(
                targetValue = if (isSel) c.accent else c.tile,
                animationSpec = tween(200)
            )
            val contentColor by animateColorAsState(
                targetValue = if (isSel) Color.White else c.text,
                animationSpec = tween(200)
            )

            Box(
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(shape)
                    .background(bgColor)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = androidx.compose.material3.ripple(),
                        onClick = { onSelect(i) }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 6.dp)
                ) {
                    Icon(
                        item.icon,
                        contentDescription = null,
                        tint = contentColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        item.label,
                        color = contentColor,
                        fontSize = 13.sp,
                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

/**
 * Map options: the map's look first (Standard or Satellite, Auto / Day / Night), then what's shown on it as tiles that light up when
 * on, then the trip tools, reports and things to find. In landscape on a wide screen it's twice as wide, in two columns, so nothing
 * needs scrolling; it still scrolls if a small screen needs it.
 */
@Composable
private fun OptionsSheet(
    engine: NavEngine,
    shareEta: () -> Unit,
    narrow: Boolean = false,
    wide: Boolean = false,
    onSettings: () -> Unit = {},
    voice: () -> Unit = {},
    close: () -> Unit
) { TextSides {
    val c = LocalVw.current
    val p = engine.prefs
    val routing = engine.route != null && !engine.previewing
    val shape = if (narrow) RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp) else RoundedCornerShape(28.dp)
    Column(
        Modifier
            .then(
                if (narrow) Modifier.fillMaxWidth().heightIn(max = 620.dp)
                else Modifier.fillMaxHeight().widthIn(max = if (wide) 760.dp else 410.dp).fillMaxWidth().padding(10.dp)
            )
            .shadow(if (narrow) 24.dp else 16.dp, shape)
            .clip(shape)
            .background(c.panel)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { },
    ) {
        if (narrow) {
            Box(
                Modifier
                    .padding(top = 10.dp, bottom = 4.dp)
                    .align(Alignment.CenterHorizontally)
                    .width(38.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(c.sub.copy(alpha = 0.35f))
            )
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = if (narrow) 6.dp else 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(L.t("Map options"), color = c.text, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            ImmIcon(Icons.Rounded.Settings, onSettings, size = 42.dp, desc = L.t("Settings"))
            Spacer(Modifier.width(8.dp))
            ImmIcon(Icons.Rounded.Close, close, size = 42.dp, desc = L.t("Close"))
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f, fill = false)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
        val mapPart: @Composable () -> Unit = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SheetHeading(L.t("Map type"))
                val sat = p.b(PreferenceKeys.SATELLITE, false)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    LookCard(Modifier.weight(1f), L.t("Standard"), false, !sat) { p.put(PreferenceKeys.SATELLITE, false) }
                    LookCard(Modifier.weight(1f), L.t("Satellite"), true, sat) { p.put(PreferenceKeys.SATELLITE, true) }
                }

                SheetHeading(L.t("Appearance & view"))
                val theme = p.s(PreferenceKeys.THEME, "auto")
                val seg = when (theme) { "day" -> 1; "night" -> 2; else -> 0 }
                ExpressiveConnectedButtonGroup(
                    items = listOf(
                        ButtonGroupItem(Icons.Rounded.BrightnessAuto, L.t("Auto")),
                        ButtonGroupItem(Icons.Rounded.LightMode, L.t("Day")),
                        ButtonGroupItem(Icons.Rounded.DarkMode, L.t("Night")),
                    ),
                    selectedIndex = seg,
                    onSelect = { i -> if (i != seg) p.put(PreferenceKeys.THEME, listOf("auto", "day", "night")[i]) }
                )
                ExpressiveConnectedButtonGroup(
                    items = listOf(
                        ButtonGroupItem(Icons.Rounded.Layers, "2D"),
                        ButtonGroupItem(Icons.Rounded.ViewInAr, "3D"),
                    ),
                    selectedIndex = if (engine.tilt3d) 1 else 0,
                    onSelect = { i -> if ((i == 1) != engine.tilt3d) engine.toggleTilt() }
                )

                fun tog(key: String, def: Boolean): Pair<Boolean, () -> Unit> { val on = p.b(key, def); return on to { p.put(key, !on) } }

                SheetHeading(L.t("Map details"))
                val details = listOf(
                    Triple(Icons.Rounded.DirectionsCar, L.t("Traffic"), tog(PreferenceKeys.TRAFFIC, true)),
                    Triple(Icons.Rounded.CameraAlt, L.t("Cameras"), tog(PreferenceKeys.HAZARD_ICONS, true)),
                    Triple(Icons.Rounded.Traffic, L.t("Traffic lights"), tog(PreferenceKeys.SIGNALS, true)),
                    Triple(Icons.Rounded.DoNotDisturbOn, L.t("Stop signs"), tog(PreferenceKeys.STOP_SIGNS, true)),
                )
                for (row in details.chunked(2)) Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for ((icon, label, st) in row) {
                        ExpressivePillToggle(icon, label, st.first, st.second, Modifier.weight(1f))
                    }
                    repeat(2 - row.size) { Spacer(Modifier.weight(1f)) }
                }

                SheetHeading(L.t("3D & environment"))
                val envLayers = listOf(
                    Triple(Icons.Rounded.Apartment, L.t("3D buildings"), tog(PreferenceKeys.BUILDINGS_3D, true)),
                    Triple(Icons.Rounded.Park, L.t("Trees"), tog(PreferenceKeys.TREES, true)),
                    Triple(Icons.Rounded.AcUnit, L.t("Weather"), tog(PreferenceKeys.RAIN_EFFECTS, false)),
                    Triple(Icons.Rounded.Lightbulb, L.t("Street lamps"), tog(PreferenceKeys.LAMPS, true)),
                    Triple(Icons.Rounded.DirectionsWalk, L.t("Footpaths"), tog(PreferenceKeys.PATHS, true)),
                    Triple(Icons.Rounded.WaterDrop, L.t("Rain radar"), tog(PreferenceKeys.RAIN_RADAR, false)),
                )
                for (row in envLayers.chunked(2)) Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for ((icon, label, st) in row) {
                        ExpressivePillToggle(icon, label, st.first, st.second, Modifier.weight(1f))
                    }
                    repeat(2 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
        val tripPart: @Composable () -> Unit = {
            if (routing) Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SheetHeading(L.t("This trip"))
                WideTiles(5, listOf(
                    TileSpec(Icons.Rounded.Mic, L.t("Voice"), c.accent, { close(); voice() }),
                    TileSpec(Icons.Rounded.Add, if (engine.via.isEmpty()) L.t("Add stop") else L.t("Stops"), c.accent, { engine.stopsEditor = true; close() }),
                    TileSpec(Icons.Rounded.DoNotDisturbOn, L.t("Avoid road"), Warn, { engine.avoidRoadAhead(); close() }),
                    TileSpec(Icons.Rounded.Route, L.t("Overview"), c.accent, { engine.overview(); close() }),
                    TileSpec(Icons.Rounded.Share, L.t("Share ETA"), Good, { shareEta(); close() }),
                ))
            }
        }
        if (wide) Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            Box(Modifier.weight(1f)) { mapPart() }
            if (routing) Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) { tripPart() }
        } else {
            // while navigating the trip tools come first; otherwise the map
            if (routing) tripPart()
            mapPart()
        }
        }
    }
} }

/** A row of choices with the chosen one filled in blue (2D / 3D, sound, day and night). */
@Composable
private fun Segments(labels: List<String>, selected: Int, onPick: (Int) -> Unit) {
    val c = LocalVw.current
    Row(
        Modifier
            .fillMaxWidth()
            .height(44.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(c.tile)
            .padding(4.dp)
    ) {
        for ((i, label) in labels.withIndex()) {
            val isSel = i == selected
            Box(
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(18.dp))
                    .background(if (isSel) c.accent else Color.Transparent)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = androidx.compose.material3.ripple(),
                        onClick = { onPick(i) }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    label,
                    color = if (isSel) Color.White else c.text,
                    fontSize = 14.sp,
                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Quick sound & guidance options bottom sheet: guidance mode (All, Alerts only, Off), chime volume,
 * voice channel, and quick prompt toggles.
 */
@Composable
private fun SoundQuickSheet(
    engine: NavEngine,
    narrow: Boolean = false,
    onSettings: () -> Unit = {},
    close: () -> Unit
) { TextSides {
    val c = LocalVw.current
    val p = engine.prefs
    val shape = if (narrow) RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp) else RoundedCornerShape(28.dp)
    Column(
        Modifier
            .then(
                if (narrow) Modifier.fillMaxWidth().heightIn(max = 520.dp)
                else Modifier.widthIn(max = 410.dp).fillMaxWidth().padding(10.dp)
            )
            .shadow(if (narrow) 24.dp else 16.dp, shape)
            .clip(shape)
            .background(c.panel)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { },
    ) {
        if (narrow) {
            Box(
                Modifier
                    .padding(top = 10.dp, bottom = 4.dp)
                    .align(Alignment.CenterHorizontally)
                    .width(38.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(c.sub.copy(alpha = 0.35f))
            )
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = if (narrow) 6.dp else 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(L.t("Sound & guidance"), color = c.text, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            ImmIcon(Icons.Rounded.Settings, onSettings, size = 42.dp, desc = L.t("Settings"))
            Spacer(Modifier.width(8.dp))
            ImmIcon(Icons.Rounded.Close, close, size = 42.dp, desc = L.t("Close"))
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f, fill = false)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            SheetHeading(L.t("Spoken guidance"))
            val soundMode = engine.soundMode
            ExpressiveConnectedButtonGroup(
                items = listOf(
                    ButtonGroupItem(Icons.Rounded.VolumeUp, L.t("All")),
                    ButtonGroupItem(Icons.Rounded.NotificationsActive, L.t("Alerts")),
                    ButtonGroupItem(Icons.Rounded.VolumeOff, L.t("Muted")),
                ),
                selectedIndex = soundMode,
                onSelect = { mode ->
                    p.put(PreferenceKeys.SOUND_MODE, mode)
                    if (mode != 2) engine.testChime()
                }
            )

            SheetHeading(L.t("Alert chime volume"))
            val curVol = p.i(PreferenceKeys.CHIME_VOL, 70).coerceIn(5, 100).toFloat()
            var sliderVol by remember(curVol) { mutableStateOf(curVol) }
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(c.tile).padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.NotificationsActive, null, tint = c.sub, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                androidx.compose.material3.Slider(
                    value = sliderVol,
                    onValueChange = { sliderVol = it },
                    onValueChangeFinished = {
                        p.put(PreferenceKeys.CHIME_VOL, sliderVol.roundToInt())
                        engine.testChime()
                    },
                    valueRange = 5f..100f,
                    modifier = Modifier.weight(1f),
                    colors = androidx.compose.material3.SliderDefaults.colors(
                        thumbColor = c.accent,
                        activeTrackColor = c.accent,
                        inactiveTrackColor = c.line
                    )
                )
                Spacer(Modifier.width(8.dp))
                Text("${sliderVol.roundToInt()}%", color = c.text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.width(42.dp))
            }

            SheetHeading(L.t("Voice channel"))
            val chan = p.s(PreferenceKeys.VOICE_CHANNEL, "nav")
            val chanIndex = if (chan == "media") 1 else 0
            ExpressiveConnectedButtonGroup(
                items = listOf(
                    ButtonGroupItem(Icons.Rounded.Navigation, L.t("Navigation")),
                    ButtonGroupItem(Icons.Rounded.PlayArrow, L.t("Media")),
                ),
                selectedIndex = chanIndex,
                onSelect = { i -> p.put(PreferenceKeys.VOICE_CHANNEL, if (i == 1) "media" else "nav") }
            )

            SheetHeading(L.t("Prompts"))
            fun tog(key: String, def: Boolean): Pair<Boolean, () -> Unit> { val on = p.b(key, def); return on to { p.put(key, !on) } }
            val (sayRoads, flipRoads) = tog(PreferenceKeys.VOICE_ROADS, true)
            val (landmarks, flipLandmarks) = tog(PreferenceKeys.LANDMARK_DIRS, true)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ExpressivePillToggle(Icons.Rounded.RecordVoiceOver, L.t("Road names"), sayRoads, flipRoads, Modifier.weight(1f))
                ExpressivePillToggle(Icons.Rounded.Navigation, L.t("Landmarks"), landmarks, flipLandmarks, Modifier.weight(1f))
            }
        }
    }
} }

private fun soundIcon(mode: Int): ImageVector = when (mode) { 0 -> Icons.Rounded.VolumeUp; 1 -> Icons.Rounded.NotificationsActive; else -> Icons.Rounded.VolumeOff }

/** Standard or Satellite, as a little picture with its name under it; outlined when it's the one in use. */
@Composable
private fun LookCard(modifier: Modifier, label: String, satellite: Boolean, selected: Boolean, onClick: () -> Unit) {
    val c = LocalVw.current
    val thumbShape = RoundedCornerShape(18.dp)
    Column(
        modifier.pressClick(onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(68.dp)
                .shadow(if (selected) 4.dp else 1.dp, thumbShape)
                .clip(thumbShape)
                .border(
                    width = if (selected) 2.5.dp else 1.dp,
                    color = if (selected) c.accent else c.sub.copy(alpha = 0.2f),
                    shape = thumbShape
                )
        ) {
            androidx.compose.foundation.Canvas(Modifier.fillMaxSize()) {
                val w = size.width; val h = size.height
                if (satellite) {
                    drawRect(Color(0xFF3E5A35))
                    drawRect(Color(0xFF6B7F4A), topLeft = Offset(w * 0.08f, h * 0.12f), size = androidx.compose.ui.geometry.Size(w * 0.3f, h * 0.38f))
                    drawRect(Color(0xFF7C6A4E), topLeft = Offset(w * 0.55f, h * 0.55f), size = androidx.compose.ui.geometry.Size(w * 0.35f, h * 0.3f))
                    drawLine(Color(0xFFBDB6A6), Offset(0f, h * 0.72f), Offset(w, h * 0.38f), strokeWidth = h * 0.08f)
                } else {
                    drawRect(if (c.dark) Color(0xFF2A3348) else Color(0xFFE9EDF3))
                    val road = if (c.dark) Color(0xFF55607A) else Color.White
                    drawLine(road, Offset(0f, h * 0.65f), Offset(w, h * 0.35f), strokeWidth = h * 0.1f)
                    drawLine(road, Offset(w * 0.35f, 0f), Offset(w * 0.5f, h), strokeWidth = h * 0.07f)
                    drawRect(if (c.dark) Color(0xFF2E4A3A) else Color(0xFFCDE8D2), topLeft = Offset(w * 0.62f, h * 0.6f), size = androidx.compose.ui.geometry.Size(w * 0.28f, h * 0.3f))
                }
            }
            if (selected) {
                Box(
                    Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(c.accent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Check, null, tint = Color.White, modifier = Modifier.size(15.dp))
                }
            }
        }
        Text(
            label,
            color = if (selected) c.accent else c.text,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

/** MD3 Expressive regular pill toggle button with leading icon, text, and active checkmark. */
@Composable
private fun ExpressivePillToggle(
    icon: ImageVector,
    label: String,
    on: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(21.dp)

    val bgColor by animateColorAsState(
        targetValue = if (on) c.accent else c.tile,
        animationSpec = tween(200)
    )
    val contentColor by animateColorAsState(
        targetValue = if (on) Color.White else c.text,
        animationSpec = tween(200)
    )

    Box(
        modifier = modifier
            .height(42.dp)
            .clip(shape)
            .background(bgColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            if (on) {
                Icon(
                    Icons.Rounded.Check,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(Modifier.width(4.dp))
            }
            Icon(
                icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                label,
                color = contentColor,
                fontSize = 12.sp,
                fontWeight = if (on) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/** A switch as a tile: lit up in blue when it's on. */
@Composable
private fun ToggleTile(modifier: Modifier, icon: ImageVector, label: String, on: Boolean, onClick: () -> Unit) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(18.dp)
    Column(
        modifier
            .clip(shape)
            .background(if (on) c.accent.copy(alpha = 0.16f) else c.tile)
            .pressClick(onClick)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(contentAlignment = Alignment.TopEnd) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .background(if (on) c.accent else Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    if (on) "$label on" else "$label off",
                    tint = if (on) Color.White else c.sub,
                    modifier = Modifier.size(22.dp)
                )
            }
            if (on) {
                Box(
                    Modifier
                        .offset(x = 4.dp, y = (-3).dp)
                        .size(15.dp)
                        .clip(CircleShape)
                        .background(c.accent)
                        .border(1.5.dp, c.panel, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Check, null, tint = Color.White, modifier = Modifier.size(9.dp))
                }
            }
        }
        Text(
            label,
            color = if (on) c.text else c.sub,
            fontSize = 12.sp,
            fontWeight = if (on) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

/** Tiles in rows of [cols] that share the width evenly. [compact]: smaller, for a row of five. */
@Composable
private fun WideTiles(cols: Int, tiles: List<TileSpec>, compact: Boolean = false) {
    val c = LocalVw.current
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (row in tiles.chunked(cols)) Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(if (compact) 6.dp else 8.dp)) {
            for (t in row) Column(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(18.dp))
                    .background(c.tile)
                    .pressClick(t.onClick)
                    .padding(vertical = if (compact) 10.dp else 12.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    Modifier
                        .size(if (compact) 34.dp else 40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(t.tint.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(t.icon, null, tint = t.tint, modifier = Modifier.size(if (compact) 20.dp else 24.dp))
                }
                Text(
                    t.label,
                    color = c.text,
                    fontSize = if (compact) 11.sp else 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
            repeat(cols - row.size) { Spacer(Modifier.weight(1f)) }
        }
    }
}

/** Bottom left: hazard badges, then the trip card with the route bar, arrival, time and distance left, and the trip buttons. */
@Composable
private fun TripArea(engine: NavEngine, shareEta: () -> Unit, narrow: Boolean = false, voice: () -> Unit = {}, alignEnd: Boolean = engine.layoutMirrored, centred: Boolean = false, onSoundSheet: () -> Unit = {}) {
    val c = LocalVw.current
    val inc = engine.incidentAhead
    val cam = engine.cameraDist
    val eta = engine.eta
    val radarOn = engine.prefs.b(PreferenceKeys.HAZARDRADAR, false)
    if (inc == null && cam == null && eta == null && (!radarOn || engine.radar.isEmpty())) return
    val mir = alignEnd
    Column(Modifier.padding(start = if (narrow || mir || centred) 0.dp else 16.dp, end = if (narrow || !mir || centred) 0.dp else 16.dp, bottom = 16.dp).animateContentSize(), verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = if (centred) Alignment.CenterHorizontally else if (mir) Alignment.End else Alignment.Start) {
        // hazard radar: the next two miles at a glance (replaces the separate camera and incident badges)
        if (radarOn) HazardRadar(engine)
        else if ((inc != null && engine.alert?.kind != "incident") || (cam != null && engine.alert?.kind != "camera")) Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (inc != null && engine.alert?.kind != "incident") HazardBadge("incident", inc.label, Geo.fmtDist(inc.dist, engine.imperial))
            if (cam != null && engine.alert?.kind != "camera") HazardBadge("camera", L.t("Speed camera"), Geo.fmtDist(cam.toDouble(), engine.imperial))
        }
        // Destination parking suggestions (docked right above the trip card)
        if (engine.parkingNear.isNotEmpty()) {
            ParkingCard(engine, Modifier.padding(horizontal = if (narrow) 16.dp else 0.dp))
        }
        eta?.let { e ->
            val dc = if (e.delayMin >= 10) Bad else if (e.delayMin >= 1) Warn else Good
            val shape = RoundedCornerShape(24.dp)
            val btnShape = RoundedCornerShape(14.dp)
            // landscape: the card is only as wide as its contents (figures, then the buttons close by), and the route bar matches that width.
            // portrait: full width, with the buttons under the figures.
            val dens = androidx.compose.ui.platform.LocalDensity.current
            var rowPx by remember { mutableStateOf(0) }
            val rowW = with(dens) { rowPx.toDp() }
            TextSides { Column(
                Modifier
                    .then(if (narrow) Modifier.fillMaxWidth().padding(horizontal = 16.dp) else Modifier)
                    .shadow(
                        elevation = 6.dp,
                        shape = shape,
                        ambientColor = Color.Black.copy(alpha = 0.12f),
                        spotColor = Color.Black.copy(alpha = 0.18f)
                    )
                    .clip(shape)
                    .background(c.surface)
                    .border(1.dp, c.line.copy(alpha = 0.65f), shape)
                    .animateContentSize()
            ) {
                val barMod = if (narrow) Modifier.fillMaxWidth() else Modifier.width(rowW)
                // the route bar across the top of the card, with room to breathe
                if (engine.showRouteBar && (narrow || rowPx > 0)) {
                    RouteBar(engine, barMod.padding(start = if (narrow) 16.dp else 18.dp, end = if (narrow) 16.dp else 18.dp, top = if (narrow) 10.dp else 11.dp, bottom = if (narrow) 3.dp else 4.dp))
                    Box(barMod.padding(horizontal = 18.dp).height(1.dp).background(c.line.copy(alpha = 0.5f)))
                }
                // electric: roughly how much battery you'll arrive with (amber under 20%, red under 10%)
                val evPct = engine.evArrivalPct()
                val evStat = evPct != null && engine.prefs.b(PreferenceKeys.EV_PCT_CARD, true)
                val evCol = if (evPct == null) c.text else if (evPct < 10) Bad else if (evPct < 20) Warn else Good
                val stats: @Composable () -> Unit = {
                    ImmStat(Geo.fmtDur(e.secs), if (e.delayMin >= 1) L.t("+{0} min traffic", e.delayMin) else L.t("time left"), dc)
                    ImmStat(e.arrive, "arrival", c.text)
                    ImmStat(Geo.fmtDist(e.dist, engine.imperial), L.t("to go"), c.text)
                    if (evStat) ImmStat("$evPct%", L.t("battery at arrival"), evCol)
                }
                val soundTint = when (engine.soundMode) {
                    0 -> c.text
                    1 -> Color(0xFFF29900)
                    else -> Bad
                }
                val soundBtn: @Composable (androidx.compose.ui.unit.Dp) -> Unit = { iconSize ->
                    Box(
                        Modifier.size(44.dp).clip(btnShape).background(c.tile).border(1.dp, c.line.copy(alpha = 0.5f), btnShape).pressClick(onLongClick = onSoundSheet) { engine.cycleSound() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(soundIcon(engine.soundMode), L.t("Sound"), tint = soundTint, modifier = Modifier.size(iconSize))
                    }
                }
                val buttons: @Composable () -> Unit = {
                    // electric: chargers along the route from here
                    if (evPct != null) Box(
                        Modifier.size(44.dp).clip(btnShape).background(c.tile).border(1.dp, c.line.copy(alpha = 0.5f), btnShape).pressClick { engine.loadNearby("charging", false) },
                        contentAlignment = Alignment.Center
                    ) { Icon(Icons.Rounded.EvStation, L.t("Chargers ahead"), tint = Good, modifier = Modifier.size(22.dp)) }
                    soundBtn(22.dp)
                    Box(
                        Modifier.size(44.dp).clip(btnShape)
                            .background(if (engine.altListOpen) c.accent else c.tile)
                            .border(1.dp, if (engine.altListOpen) c.accent else c.line.copy(alpha = 0.5f), btnShape)
                            .pressClick { if (engine.altListOpen) engine.closeAlternatives() else engine.findAlternatives() },
                        contentAlignment = Alignment.Center
                    ) {
                        val altTint = if (engine.altListOpen) (if (c.accent.luminance() > 0.5f) Color(0xFF003258) else Color.White) else c.text
                        Icon(Icons.Rounded.AltRoute, L.t("Other routes"), tint = altTint, modifier = Modifier.size(22.dp))
                    }
                    Box(
                        Modifier.size(44.dp).clip(btnShape).background(Bad).pressClick { engine.endRoute() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Close, L.t("End route"), tint = Color.White, modifier = Modifier.size(22.dp))
                    }
                }
                if (!narrow) Row(
                    Modifier.widthIn(min = 360.dp).onSizeChanged { rowPx = it.width }.padding(start = 18.dp, end = 12.dp, top = 9.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(22.dp),
                ) {
                    stats()
                    Row(Modifier.padding(start = 4.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) { buttons() }
                } else androidx.compose.foundation.layout.BoxWithConstraints(Modifier.fillMaxWidth()) {
                    // portrait: one compact line (figures, then the buttons), so the card stays low and clear of your arrow. When it can't
                    // all fit (an electric car adds a fourth figure and a fifth button), the buttons go on a line under the figures:
                    // squeezed onto one line the figures ran into each other ("21 min14:1216 km75")
                    val nStats = if (evStat) 4 else 3
                    val nButtons = (if (evPct != null) 1 else 0) + 3
                    val oneLine = maxWidth >= (nStats * 70 + nButtons * 44 + 24).dp
                    val figures: @Composable (Modifier) -> Unit = { m ->
                        Row(m, horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            ImmStat(Geo.fmtDur(e.secs), if (e.delayMin >= 1) L.t("+{0} min", e.delayMin) else L.t("time left"), dc, compact = true)
                            ImmStat(e.arrive, "arrival", c.text, compact = true)
                            ImmStat(Geo.fmtDist(e.dist, engine.imperial), L.t("to go"), c.text, compact = true)
                            if (evStat) ImmStat("$evPct%", "battery", evCol, compact = true)
                        }
                    }
                    val smallButtons: @Composable (Modifier) -> Unit = { m ->
                        Row(m, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (evPct != null) Box(
                                Modifier.size(44.dp).clip(btnShape).background(c.tile).border(1.dp, c.line.copy(alpha = 0.5f), btnShape).pressClick { engine.loadNearby("charging", false) },
                                contentAlignment = Alignment.Center
                            ) { Icon(Icons.Rounded.EvStation, L.t("Chargers ahead"), tint = Good, modifier = Modifier.size(20.dp)) }
                            soundBtn(20.dp)
                            Box(
                                Modifier.size(44.dp).clip(btnShape)
                                    .background(if (engine.altListOpen) c.accent else c.tile)
                                    .border(1.dp, if (engine.altListOpen) c.accent else c.line.copy(alpha = 0.5f), btnShape)
                                    .pressClick { if (engine.altListOpen) engine.closeAlternatives() else engine.findAlternatives() },
                                contentAlignment = Alignment.Center
                            ) {
                                val altTint = if (engine.altListOpen) (if (c.accent.luminance() > 0.5f) Color(0xFF003258) else Color.White) else c.text
                                Icon(Icons.Rounded.AltRoute, L.t("Other routes"), tint = altTint, modifier = Modifier.size(22.dp))
                            }
                            Box(
                                Modifier.size(44.dp).clip(btnShape).background(Bad).pressClick { engine.endRoute() },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.Close, L.t("End route"), tint = Color.White, modifier = Modifier.size(22.dp))
                            }
                        }
                    }
                    if (oneLine) Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        figures(Modifier.weight(1f))
                        smallButtons(Modifier.padding(start = 12.dp))
                    } else Column(Modifier.fillMaxWidth().padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        figures(Modifier.fillMaxWidth().padding(end = 4.dp))
                        smallButtons(Modifier.align(Alignment.End))
                    }
                }
            } }
        }
    }
}

@Composable
private fun ImmCompass(engine: NavEngine) {
    val c = LocalVw.current
    ImmCircle(onClick = { engine.toggleNorthUp() }, size = 52.dp, active = false) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(width = 4.dp, height = 8.dp).clip(RoundedCornerShape(2.dp)).background(Bad))
            Text("N", color = if (engine.northUp) c.accent else c.text, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
    }
}

/** Speed limit sign beside a large readout of your current speed. */
@Composable
internal fun ImmSpeed(engine: NavEngine) {
    // the size from Settings (100% = the standard size): it's laid out at that size, so it keeps clear of the edges and other cards
    val pct = engine.prefs.i(PreferenceKeys.SPEED_SIZE, 100).coerceIn(50, 200)
    if (pct == 100) { SpeedWithNext(engine); return }
    val base = androidx.compose.ui.platform.LocalDensity.current
    androidx.compose.runtime.CompositionLocalProvider(
        androidx.compose.ui.platform.LocalDensity provides androidx.compose.ui.unit.Density(base.density * pct / 100f, base.fontScale),
    ) { SpeedWithNext(engine) }
}

private var testNextLimit by mutableStateOf<Pair<Double, Double>?>(null)

/**
 * MD3 Upcoming Speed Limit Card:
 * Appears directly above the speedometer when approaching a speed limit change on the route.
 */
@Composable
private fun UpcomingSpeedCard(
    engine: NavEngine,
    nx: Pair<Double, Double>,
    k: Double,
    width: Dp,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val lim = engine.speedLimit ?: 0.0
    val c = LocalVw.current
    val nextLimitMps = nx.first
    val isDrop = lim > 0 && nextLimitMps < (lim - 0.5)
    val isIncrease = lim > 0 && nextLimitMps > (lim + 0.5)
    val accentCol = if (isDrop) Warn else if (isIncrease) c.accent else c.text
    val bgCol = if (isDrop) androidx.compose.ui.graphics.lerp(c.surface, Warn, 0.16f)
                else if (isIncrease) androidx.compose.ui.graphics.lerp(c.surface, c.accent, 0.14f)
                else c.surface
    val borderCol = if (isDrop) Warn.copy(alpha = 0.85f)
                    else if (isIncrease) c.accent.copy(alpha = 0.80f)
                    else c.line.copy(alpha = 0.6f)
    val cardShape = RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp, bottomStart = 8.dp, bottomEnd = 8.dp)
    val num = "${(Math.round(nx.first * k / 5.0) * 5)}"
    val dist = Geo.fmtDist(nx.second, engine.imperial)

    Row(
        modifier = modifier
            .width(width)
            .shadow(
                4.dp,
                cardShape,
                ambientColor = if (isDrop) Warn.copy(alpha = 0.25f) else Color.Black.copy(alpha = 0.12f),
                spotColor = if (isDrop) Warn.copy(alpha = 0.35f) else Color.Black.copy(alpha = 0.18f)
            )
            .clip(cardShape)
            .background(bgCol)
            .border(1.2.dp, borderCol, cardShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            if (isDrop) Icons.Rounded.ArrowDownward else Icons.Rounded.ArrowUpward,
            contentDescription = null,
            tint = accentCol,
            modifier = Modifier.size(13.dp)
        )
        Spacer(Modifier.width(4.dp))
        Text(
            num,
            color = if (isDrop) Warn else c.text,
            fontSize = 13.sp,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 1
        )
        Spacer(Modifier.width(6.dp))
        Text(
            dist,
            color = c.sub,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

/** The speed, with the next speed limit on the route (when it changes within about half a mile) small above it. */
@Composable
private fun SpeedWithNext(engine: NavEngine) {
    SpeedBlock(engine)
}

@Composable
private fun SpeedBlock(engine: NavEngine) {
    val c = LocalVw.current
    val show = engine.prefs.b(PreferenceKeys.MAPSPEED, true)
    val lim = engine.speedLimit
    if (lim == null && !show) return
    val k = if (engine.imperial) 2.23694 else 3.6
    if (engine.prefs.b(PreferenceKeys.SPEEDRING, true)) { SpeedRing(engine, show, k); return }
    val sp = engine.fix?.speed ?: 0.0
    val ratio = if (lim != null && lim > 0 && !engine.limitEstimated) (sp / lim).toFloat() else 0f
    val over = engine.overLimit || ratio > 1.04f
    val nx = engine.nextLimit ?: testNextLimit
    val showNext = nx != null && engine.prefs.b(PreferenceKeys.NEXT_LIMIT, true)
    val hasUpcoming = showNext && nx != null

    val blockCorner by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (hasUpcoming || over) 10.dp else 22.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "blockSquircle"
    )
    val blockShape = RoundedCornerShape(blockCorner)

    val blockBg by androidx.compose.animation.animateColorAsState(
        targetValue = if (over) androidx.compose.ui.graphics.lerp(c.surface, Bad, 0.14f) else c.surface,
        animationSpec = androidx.compose.animation.core.tween(300),
        label = "blockBg"
    )
    val blockBorderColor by androidx.compose.animation.animateColorAsState(
        targetValue = if (over) Bad.copy(alpha = 0.85f) else c.line.copy(alpha = 0.5f),
        animationSpec = androidx.compose.animation.core.tween(300),
        label = "blockBorderColor"
    )
    val blockBorderWidth by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (over) 2.dp else 1.dp,
        label = "blockBorderWidth"
    )
    Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        if (show && engine.mirrored && !engine.isCar && lim != null) SpeedLimitSign(engine, 70.dp, onClick = {
            testNextLimit = if (testNextLimit == null) Pair(35.0 / 2.23694, 152.4) else if (testNextLimit!!.first < 20.0) Pair(65.0 / 2.23694, 304.8) else null
        })
        if (show) Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AnimatedVisibility(
                visible = hasUpcoming,
                enter = fadeIn(tween(180)) + androidx.compose.animation.expandVertically(spring(Spring.DampingRatioMediumBouncy)),
                exit = fadeOut(tween(150)) + androidx.compose.animation.shrinkVertically(tween(150))
            ) {
                if (nx != null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        UpcomingSpeedCard(engine, nx, k, width = 78.dp, onClick = {
                            testNextLimit = if (testNextLimit == null) Pair(35.0 / 2.23694, 152.4) else if (testNextLimit!!.first < 20.0) Pair(65.0 / 2.23694, 304.8) else null
                        })
                        Spacer(Modifier.height(4.dp))
                    }
                }
            }
            Column(
                Modifier
                    .width(78.dp)
                    .shadow(if (over) 8.dp else 6.dp, blockShape, ambientColor = if (over) Bad.copy(alpha = 0.25f) else Color.Black.copy(alpha = 0.12f), spotColor = if (over) Bad.copy(alpha = 0.35f) else Color.Black.copy(alpha = 0.18f))
                    .clip(blockShape)
                    .background(blockBg)
                    .border(blockBorderWidth, blockBorderColor, blockShape)
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("${Math.round((engine.fix?.speed ?: 0.0) * k)}", color = speedTint(engine) ?: c.text, fontSize = 30.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(if (engine.imperial) "mph" else "km/h", color = c.sub, fontSize = 12.sp)
            }
        }
        if (lim != null && !(show && engine.mirrored && !engine.isCar)) SpeedLimitSign(engine, 70.dp, onClick = {
            testNextLimit = if (testNextLimit == null) Pair(35.0 / 2.23694, 152.4) else if (testNextLimit!!.first < 20.0) Pair(65.0 / 2.23694, 304.8) else null
        })
    }
}

/**
 * Speedometer ring: a glowing arc that fills towards the limit and warms to amber, then red, as you near or pass it,
 * with your speed in the middle and the limit sign tucked against it.
 *
 * MD3 Expressive Morphing Architecture:
 * - Normal cruising: Circle (top = 52.dp, bottom = 52.dp)
 * - Approaching speed change: Arch (top = 14.dp square to dock upcoming limit card, bottom = 52.dp rounded)
 * - Alert over limit: Squircle (bottom = 18.dp) with alert border and radiant glow
 */
@Composable
private fun SpeedRing(engine: NavEngine, show: Boolean, k: Double) {
    val c = LocalVw.current
    val lim = engine.speedLimit
    val sp = engine.fix?.speed ?: 0.0
    val full = if (lim != null && lim > 0) lim * 1.2 else 31.3          // the ring is full at 20% over the limit (or 70 mph with no limit)
    val target = (sp / full).toFloat().coerceIn(0f, 1f)
    val frac by androidx.compose.animation.core.animateFloatAsState(target, androidx.compose.animation.core.tween(350), label = "ring")
    val ratio = if (lim != null && lim > 0 && !engine.limitEstimated) (sp / lim).toFloat() else 0f
    var testOver by remember { mutableStateOf(false) }
    val over = engine.overLimit || ratio > 1.04f || testOver
    val col = when {
        over -> Bad
        ratio >= 0.9f -> androidx.compose.ui.graphics.lerp(Warn, Bad, ((ratio - 0.9f) / 0.14f).coerceIn(0f, 1f))
        else -> c.accent
    }
    val arcCol by androidx.compose.animation.animateColorAsState(col, androidx.compose.animation.core.tween(400), label = "ringCol")

    val nx = engine.nextLimit ?: testNextLimit
    val showNext = nx != null && engine.prefs.b(PreferenceKeys.NEXT_LIMIT, true)
    val hasUpcoming = showNext && nx != null

    // Top corners: morph to 14.dp (square top) when upcoming limit card appears above it
    val targetTopCorner = when {
        hasUpcoming -> 14.dp
        over -> 18.dp
        else -> 52.dp
    }
    // Bottom corners: rounded (52.dp) normally, 18.dp (squircle) when over limit
    val targetBottomCorner = when {
        over -> 18.dp
        else -> 52.dp
    }

    val topCorner by androidx.compose.animation.core.animateDpAsState(
        targetValue = targetTopCorner,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "speedTopCorner"
    )
    val bottomCorner by androidx.compose.animation.core.animateDpAsState(
        targetValue = targetBottomCorner,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "speedBottomCorner"
    )
    val speedShape = RoundedCornerShape(
        topStart = topCorner,
        topEnd = topCorner,
        bottomStart = bottomCorner,
        bottomEnd = bottomCorner
    )

    val speedBg by androidx.compose.animation.animateColorAsState(
        targetValue = if (over) androidx.compose.ui.graphics.lerp(c.surface, Bad, 0.14f) else c.surface,
        animationSpec = androidx.compose.animation.core.tween(300),
        label = "speedBg"
    )
    val speedBorderColor by androidx.compose.animation.animateColorAsState(
        targetValue = if (over) Bad.copy(alpha = 0.85f) else c.line.copy(alpha = 0.5f),
        animationSpec = androidx.compose.animation.core.tween(300),
        label = "speedBorderColor"
    )
    val speedBorderWidth by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (over) 2.dp else 1.dp,
        label = "speedBorderWidth"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AnimatedVisibility(
            visible = hasUpcoming,
            enter = fadeIn(tween(180)) + androidx.compose.animation.expandVertically(spring(Spring.DampingRatioMediumBouncy)) + androidx.compose.animation.slideInVertically(spring(Spring.DampingRatioMediumBouncy)) { -it / 2 },
            exit = fadeOut(tween(150)) + androidx.compose.animation.shrinkVertically(tween(150)) + androidx.compose.animation.slideOutVertically { -it / 2 }
        ) {
            if (nx != null) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    UpcomingSpeedCard(
                        engine = engine,
                        nx = nx,
                        k = k,
                        width = 104.dp,
                        onClick = {
                            testNextLimit = if (testNextLimit == null) {
                                Pair(35.0 / 2.23694, 152.4)
                            } else if (testNextLimit!!.first < 20.0) {
                                Pair(65.0 / 2.23694, 304.8)
                            } else {
                                null
                            }
                        }
                    )
                    Spacer(Modifier.height(4.dp))
                }
            }
        }

        Box(contentAlignment = Alignment.Center) {
            if (show) Box(
                Modifier
                    .size(104.dp)
                    .shadow(
                        elevation = if (over) 8.dp else 6.dp,
                        shape = speedShape,
                        ambientColor = if (over) Bad.copy(alpha = 0.25f) else Color.Black.copy(alpha = 0.12f),
                        spotColor = if (over) Bad.copy(alpha = 0.35f) else Color.Black.copy(alpha = 0.18f)
                    )
                    .clip(speedShape)
                    .background(speedBg)
                    .border(speedBorderWidth, speedBorderColor, speedShape)
                    .clickable { testOver = !testOver },
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.foundation.Canvas(Modifier.fillMaxSize().padding(8.dp)) {
                    val sw = 7.dp.toPx()
                    val inset = sw / 2 + 4.dp.toPx()
                    val tl = Offset(inset, inset)
                    val sz = androidx.compose.ui.geometry.Size(size.width - inset * 2, size.height - inset * 2)
                    val cap = androidx.compose.ui.graphics.drawscope.Stroke(width = sw, cap = androidx.compose.ui.graphics.StrokeCap.Round)
                    drawArc(c.tile, 135f, 270f, false, tl, sz, style = cap)
                    if (frac > 0.005f) {
                        // a soft glow under the arc, then the arc itself
                        drawArc(arcCol.copy(alpha = 0.28f), 135f, 270f * frac, false, tl, sz, style = androidx.compose.ui.graphics.drawscope.Stroke(width = sw * 2.4f, cap = androidx.compose.ui.graphics.StrokeCap.Round))
                        drawArc(arcCol, 135f, 270f * frac, false, tl, sz, style = cap)
                    }
                    // a tick where the limit sits on the ring
                    if (lim != null && lim > 0) {
                        val ang = Math.toRadians(135.0 + 270.0 * (lim / full).coerceIn(0.0, 1.0))
                        val r0 = sz.width / 2 - sw; val r1 = sz.width / 2 + sw
                        val cx = size.width / 2; val cy = size.height / 2
                        drawLine(c.text.copy(alpha = 0.7f), Offset(cx + (kotlin.math.cos(ang) * r0).toFloat(), cy + (kotlin.math.sin(ang) * r0).toFloat()),
                            Offset(cx + (kotlin.math.cos(ang) * r1).toFloat(), cy + (kotlin.math.sin(ang) * r1).toFloat()), 2.5.dp.toPx())
                    }
                }
                // the number sits exactly in the middle of the ring; the unit goes in the gap at the bottom of the arc
                val num = "${Math.round(sp * k)}"
                Text(num, color = speedTint(engine) ?: c.text, fontSize = if (num.length >= 3) 27.sp else 33.sp, fontWeight = FontWeight.Bold, maxLines = 1,
                    style = androidx.compose.ui.text.TextStyle(platformStyle = androidx.compose.ui.text.PlatformTextStyle(includeFontPadding = false), lineHeight = 33.sp,
                        lineHeightStyle = androidx.compose.ui.text.style.LineHeightStyle(androidx.compose.ui.text.style.LineHeightStyle.Alignment.Center, androidx.compose.ui.text.style.LineHeightStyle.Trim.Both)))
                Text(if (engine.imperial) "mph" else "km/h", color = c.sub, fontSize = 11.sp, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 9.dp))
            }
            // The limit sign goes on the speed's inner side, so it never runs off the screen: the left normally, the right when the
            // app is mirrored for left-hand drive (the speed is then on the left edge). Android Auto never mirrors: its speed is
            // always on the right.
            val signRight = engine.mirrored && !engine.isCar
            if (lim != null) Box(
                Modifier.align(if (!show) Alignment.Center else if (signRight) Alignment.TopEnd else Alignment.TopStart)
                    .offset(x = if (!show) 0.dp else if (signRight) 30.dp else (-30).dp, y = if (show) (-18).dp else 0.dp)
            ) {
                SpeedLimitSign(
                    engine,
                    if (!show) 70.dp else if (engine.limitSignStyle != "round") 58.dp else 50.dp,
                    onClick = {
                        testNextLimit = if (testNextLimit == null) {
                            Pair(35.0 / 2.23694, 152.4)
                        } else if (testNextLimit!!.first < 20.0) {
                            Pair(65.0 / 2.23694, 304.8)
                        } else {
                            null
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun JunctionControlBadge(control: String, modifier: Modifier = Modifier) {
    when (control) {
        "lights" -> Row(
            modifier
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFF20242A))
                .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                .padding(horizontal = 6.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(5.dp).clip(CircleShape).background(Color(0xFFEA4335)))
            Box(Modifier.size(5.dp).clip(CircleShape).background(Color(0xFFFBBC04)))
            Box(Modifier.size(5.dp).clip(CircleShape).background(Color(0xFF34A853)))
        }
        "stop" -> Box(
            modifier
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFFD32F2F))
                .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(6.dp))
                .padding(horizontal = 6.dp, vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("STOP", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, maxLines = 1)
        }
    }
}

@Composable
internal fun ImmTurnCard(
    engine: NavEngine, t: com.headunit.launcher.TurnInfo, compact: Boolean = false,
    /** Android Auto: no written lane advice under the lane arrows (the arrows already say it). */
    car: Boolean = false,
    /** Android Auto with the turn still far off: just one line (arrow, distance, road), so more of the map shows. */
    slim: Boolean = false,
    /** Extra row along the bottom of the card (Android Auto puts the hazards ahead there). */
    footer: (@Composable () -> Unit)? = null,
) { TextSides {
    val shape = RoundedCornerShape(24.dp)
    val c = LocalVw.current
    val frac = ((450.0 - t.dist) / 450.0).coerceIn(0.0, 1.0).toFloat()
    // living card: it grows a touch and starts to glow as the turn comes up, and pulses in the last 80 m
    val alive = engine.prefs.b(PreferenceKeys.LIVECARD, true)
    val near = alive && t.dist < 300.0
    val grow by androidx.compose.animation.core.animateFloatAsState(if (near) 1f + 0.035f * frac else 1f, androidx.compose.animation.core.tween(400), label = "grow")
    val glow by androidx.compose.animation.core.animateFloatAsState(if (near) (0.25f + 0.55f * frac) else 0f, androidx.compose.animation.core.tween(500), label = "glow")
    // only runs in the last 80 m, so the screen isn't redrawn constantly the rest of the time
    // read only while drawing, so the pulse repaints the card without recomposing it 60 times a second
    val pulse = rememberPulse(alive && t.dist < 80.0, 650)
    val navGreenDark = Color(0xFF0C563B)
    val navGreenLight = Color(0xFF0E6E4D)
    val turnBg = if (c.dark) androidx.compose.ui.graphics.lerp(navGreenDark, Color(0xFF107D57), 0.15f * glow) else androidx.compose.ui.graphics.lerp(navGreenLight, navGreenDark, 0.15f * glow)
    Column(
        Modifier.fillMaxWidth()
            .shadow(
                elevation = (if (compact) 4f else 6f + 4f * glow).dp,
                shape = shape,
                clip = false,
                ambientColor = Color.Black.copy(alpha = 0.18f),
                spotColor = Color.Black.copy(alpha = 0.28f)
            )
            .clip(shape)
            .background(turnBg)
            .border(1.dp, Color.White.copy(alpha = 0.16f), shape)
            .drawWithContent {
                drawContent()
                val pv = pulse.value
                if (pv > 0.01f) {
                    drawRect(Color.White.copy(alpha = 0.08f * pv))
                }
            }
            .animateContentSize()
            // tap for the list of every turn on the route
            .clickable { engine.itineraryOpen = true },
    ) {
        if (slim) Row(Modifier.padding(horizontal = 14.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
            ManeuverArrow(t.maneuver, Geo.maneuverAngle(t.maneuver), Modifier.size(34.dp), roundaboutExit = t.exit, roundaboutClockwise = !engine.mirrored, exitAngle = roundaboutTurn(t.rbIn, t.rbOut))
            RollText(Geo.fmtDist(t.dist, engine.imperial), Color.White, 25.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 10.dp))
            JunctionControlBadge(t.junctionControl, Modifier.padding(start = 10.dp))
            Text(if (t.landmark.isNotBlank()) t.landmark + (if (t.street.isNotBlank()) " · " + t.street else "") else t.street, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(start = 10.dp))
        } else {
        val thenIcon = t.thenManeuver != null && engine.prefs.s(PreferenceKeys.THEN_STYLE, "row") == "icon"
        Row(Modifier.padding(start = if (compact) 12.dp else 18.dp, end = if (compact) 12.dp else 16.dp, top = if (compact) 9.dp else 16.dp, bottom = if (compact) 8.dp else 12.dp), verticalAlignment = Alignment.CenterVertically) {
            ManeuverArrow(t.maneuver, Geo.maneuverAngle(t.maneuver), Modifier.size(if (compact) 42.dp else 60.dp), roundaboutExit = t.exit, roundaboutClockwise = !engine.mirrored, exitAngle = roundaboutTurn(t.rbIn, t.rbOut))
            Column(Modifier.padding(start = if (compact) 9.dp else 16.dp).weight(1f)) {
                // at traffic lights or a stop sign: that in big ("At the lights"), and the distance moves down beside the road name
                val lmk = t.landmark.isNotBlank()
                if (lmk) Text(t.landmark, color = Color.White, fontSize = if (compact) 24.sp else 31.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                else RollText(Geo.fmtDist(t.dist, engine.imperial), Color.White, if (compact) 28.sp else 38.sp, fontWeight = FontWeight.Bold)
                val ukSign = engine.prefs.b(PreferenceKeys.UKSIGNS, true) && (t.sign.isNotBlank() && t.sign != t.street || t.tag.startsWith("Exit"))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    JunctionControlBadge(t.junctionControl)
                    if (t.tag.isNotBlank() && !(ukSign && t.tag.startsWith("Exit"))) Text(t.tag, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1,
                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color.White.copy(alpha = 0.18f)).padding(horizontal = 7.dp, vertical = 2.dp))
                    if (!ukSign && t.sign.isNotBlank() && t.sign != t.street) Text(t.sign, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.widthIn(max = 130.dp).clip(RoundedCornerShape(6.dp)).background(Color(0xFF1E8E55)).padding(horizontal = 7.dp, vertical = 2.dp))
                    Text(if (lmk) Geo.fmtDist(t.dist, engine.imperial) + (if (t.street.isNotBlank()) " · " + t.street else "") else t.street, color = Color.White, fontSize = if (compact) 16.sp else 19.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            // the turn straight after, as a small arrow (the "Then" line below is used instead when that style is chosen)
            if (thenIcon && t.thenManeuver != null) Column(Modifier.padding(start = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier.size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Black.copy(alpha = 0.25f))
                        .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    ManeuverArrow(t.thenManeuver, Geo.maneuverAngle(t.thenManeuver), Modifier.size(28.dp), roundaboutExit = t.thenExit, roundaboutClockwise = !engine.mirrored)
                }
                Text("then", color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 2.dp))
            }
        }
        // Explicit slip-road / motorway-exit cue. Lane guidance alone can be ambiguous on
        // fast roads, so make the exit manoeuvre visible in the turn card as well.
        val maneuverUpper = t.maneuver.uppercase()
        val exitLike = t.exitNo.isNotBlank() ||
            t.tag.startsWith("Exit", ignoreCase = true) ||
            maneuverUpper.contains("EXIT") ||
            maneuverUpper.contains("OFF_RAMP") ||
            maneuverUpper == "TAKE_EXIT" ||
            maneuverUpper.startsWith("MOTORWAY_EXIT")
        // Only when the UK road sign below isn't shown: it already carries the exit, and the same thing twice on the card is clutter.
        val signShown = engine.prefs.b(PreferenceKeys.UKSIGNS, true) && (t.sign.isNotBlank() && t.sign != t.street || t.tag.startsWith("Exit"))
        if (exitLike && !signShown && !maneuverUpper.startsWith("ROUNDABOUT")) {
            val exitLabel = t.exitNo.ifBlank {
                t.tag.replaceFirst(Regex("^Exit\\s*", RegexOption.IGNORE_CASE), "").trim().takeIf { it.isNotBlank() }.orEmpty()
            }
            Row(
                Modifier.fillMaxWidth()
                    .padding(start = if (compact) 12.dp else 16.dp, end = if (compact) 12.dp else 16.dp, bottom = 6.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF1554A8))
                    .padding(horizontal = 10.dp, vertical = if (compact) 5.dp else 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("↗", color = Color.White, fontSize = if (compact) 19.sp else 22.sp, fontWeight = FontWeight.ExtraBold)
                Text(
                    if (exitLabel.isNotBlank()) L.t("EXIT  {0}", exitLabel) else L.t("EXIT / SLIP ROAD"),
                    color = Color.White,
                    fontSize = if (compact) 13.sp else 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(start = 7.dp)
                )
                Spacer(Modifier.weight(1f))
                Text("↗", color = Color.White.copy(alpha = 0.9f), fontSize = if (compact) 18.sp else 20.sp, fontWeight = FontWeight.Bold)
            }
        }
        // A proper UK direction sign: blue for motorways, green for primary roads, white for local roads.
        if (engine.prefs.b(PreferenceKeys.UKSIGNS, true) && (t.sign.isNotBlank() && t.sign != t.street || t.tag.startsWith("Exit")))
            UkSign(t.sign, t.tag.removePrefix("Exit ").takeIf { t.tag.startsWith("Exit") }.orEmpty(), t.street, Modifier.padding(start = if (compact) 12.dp else 16.dp, end = if (compact) 12.dp else 16.dp, bottom = if (compact) 5.dp else 12.dp))
        // (the lanes stay on a small car screen too: they were left off with everything else, so small screens had no lane guidance)
        if ((!compact || car) && engine.prefs.b(PreferenceKeys.LANE_STRIP, true)) t.lanes?.let { ls ->
            // lane hero view: before a complex junction the lanes grow into a big picture with yours lit; simple ones keep the strip
            // (not in Android Auto: the big lane picture made the card grow to fill much of a car screen as soon as a junction came up)
            val hero = !car && engine.prefs.s(PreferenceKeys.LANE_STYLE, "hero") == "hero" && ls.lanes.size >= 2 && t.dist < 900.0
            if (hero) FixedSides { LaneHero(ls, t.maneuver, if (car) null else t.laneAdvice) }
            else {
                Box(Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = 0.12f)))
                Box(Modifier.fillMaxWidth().background(Color.Black.copy(alpha = 0.20f)).padding(vertical = 4.dp), contentAlignment = Alignment.Center) {
                    FixedSides { LaneRow(ls, t.maneuver, t.dist < 400.0) }
                }
            }
        }
        val heroShown = !car && engine.prefs.b(PreferenceKeys.LANE_STRIP, true) && engine.prefs.s(PreferenceKeys.LANE_STYLE, "hero") == "hero" && (t.lanes?.lanes?.size ?: 0) >= 2 && t.dist < 900.0
        if (!compact && !heroShown && !(car && t.lanes != null && engine.prefs.b(PreferenceKeys.LANE_STRIP, true))) t.laneAdvice?.let {
            Box(Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = 0.12f)))
            Text(it, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.fillMaxWidth().background(Color.Black.copy(alpha = 0.20f)).padding(horizontal = 18.dp, vertical = 6.dp))
        }
        // (the "then" line stays on a small car screen too)
        if ((!compact || car) && t.thenManeuver != null && !thenIcon) {
            Box(Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = 0.12f)))
            Row(Modifier.fillMaxWidth().background(Color.Black.copy(alpha = 0.20f)).padding(horizontal = 18.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                ManeuverArrow(t.thenManeuver, Geo.maneuverAngle(t.thenManeuver), Modifier.size(22.dp), roundaboutExit = t.thenExit, roundaboutClockwise = !engine.mirrored)
                Text(t.thenText, color = Color.White.copy(alpha = 0.92f), fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(start = 10.dp))
            }
        }
        } // (end of the full card)
        footer?.invoke()
        Box(Modifier.fillMaxWidth().height(4.dp).background(Color.Black.copy(alpha = 0.18f))) {
            Box(Modifier.fillMaxWidth(frac).fillMaxHeight().background(Color.White.copy(alpha = 0.9f)))
        }
    }
} }

@Composable
internal fun ExpressivePlaceIcon(p: Place, size: androidx.compose.ui.unit.Dp = 42.dp) {
    val c = LocalVw.current
    PlaceLogo(p, size) {
        val lower = remember(p) { (p.name + " " + p.sub).lowercase() }
        val (icon, bg, tint) = remember(lower) {
            when {
                lower.contains("airport") || lower.contains("terminal") || lower.contains("aerodrome") ->
                    Triple(Icons.Rounded.Flight, Color(0xFFE8DEF8), Color(0xFF6750A4))
                lower.contains("gas") || lower.contains("fuel") || lower.contains("petrol") || lower.contains("diesel") || lower.contains("chevron") || lower.contains("shell") ->
                    Triple(Icons.Rounded.LocalGasStation, Color(0xFFFFDBCF), Color(0xFFB3261E))
                lower.contains("supercharger") || lower.contains("charging") || lower.contains("ev ") || lower.contains("electric") ->
                    Triple(Icons.Rounded.EvStation, Color(0xFFC4EED0), Color(0xFF146C2E))
                lower.contains("coffee") || lower.contains("cafe") || lower.contains("starbucks") ->
                    Triple(Icons.Rounded.LocalCafe, Color(0xFFFFDCC2), Color(0xFF825500))
                lower.contains("restaurant") || lower.contains("food") || lower.contains("pizza") || lower.contains("burger") || lower.contains("diner") ->
                    Triple(Icons.Rounded.Restaurant, Color(0xFFFFD8E4), Color(0xFF8C1D18))
                lower.contains("hotel") || lower.contains("motel") || lower.contains("inn") || lower.contains("suites") ->
                    Triple(Icons.Rounded.Hotel, Color(0xFFD3E3FD), Color(0xFF0B57D0))
                lower.contains("parking") || lower.contains("garage") ->
                    Triple(Icons.Rounded.LocalParking, Color(0xFFEADDFF), Color(0xFF21005D))
                lower.contains("market") || lower.contains("grocery") || lower.contains("store") || lower.contains("shop") ->
                    Triple(Icons.Rounded.Storefront, Color(0xFFD0F8EC), Color(0xFF006B56))
                else ->
                    Triple(Icons.Rounded.Place, c.tile, Color(0xFFEA4335))
            }
        }
        Box(
            Modifier.size(size).clip(RoundedCornerShape(14.dp)).background(bg),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = tint, modifier = Modifier.size(size * 0.52f))
        }
    }
}

@Composable
private fun ImmSearch(
    engine: NavEngine,
    q: String,
    onQ: (String) -> Unit,
    locked: Boolean,
    focus: FocusRequester,
    searchActive: Boolean,
    onSearchActiveChange: (Boolean) -> Unit,
    onDismissSearch: () -> Unit,
    voice: () -> Unit
) { TextSides {
    val c = LocalVw.current
    // MD3 Expressive Outlined Squircle Search Bar (16dp rounded corners with crisp border)
    val shape = RoundedCornerShape(16.dp)
    val focusManager = LocalFocusManager.current

    Box(
        Modifier
            .fillMaxWidth()
            .height(56.dp)
            .shadow(
                elevation = if (searchActive) 4.dp else 2.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.12f)
            )
            .clip(shape)
            .background(c.surface)
            .border(
                width = if (searchActive) 2.dp else 1.dp,
                color = if (searchActive) c.accent else c.line.copy(alpha = 0.7f),
                shape = shape
            )
    ) {
        TextField(
            value = q,
            onValueChange = {
                onQ(it)
                if (it.isNotEmpty()) onSearchActiveChange(true)
            },
            enabled = !locked,
            placeholder = {
                Text(
                    if (locked) L.t("Tap the mic to search while driving") else L.t("Where to?"),
                    fontSize = if (locked) 15.sp else 17.sp,
                    fontWeight = FontWeight.Normal,
                    color = c.sub
                )
            },
            leadingIcon = {
                AnimatedContent(
                    targetState = searchActive || q.isNotEmpty(),
                    transitionSpec = {
                        (fadeIn(animationSpec = tween(180)) + scaleIn(initialScale = 0.8f)) togetherWith
                        (fadeOut(animationSpec = tween(140)) + scaleOut(targetScale = 0.8f))
                    },
                    label = "searchLeadingIcon"
                ) { isBack ->
                    if (isBack) {
                        Box(
                            Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = androidx.compose.material3.ripple(),
                                    onClick = onDismissSearch
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.ArrowBack, L.t("Back"), tint = c.text, modifier = Modifier.size(24.dp))
                        }
                    } else {
                        Icon(Icons.Rounded.Search, null, tint = c.accent, modifier = Modifier.size(24.dp))
                    }
                }
            },
            trailingIcon = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AnimatedVisibility(
                        visible = q.isNotEmpty(),
                        enter = fadeIn(tween(180)) + scaleIn(spring(Spring.DampingRatioMediumBouncy)),
                        exit = fadeOut(tween(120)) + scaleOut()
                    ) {
                        Box(
                            Modifier
                                .padding(end = 4.dp)
                                .size(38.dp)
                                .clip(CircleShape)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = androidx.compose.material3.ripple(),
                                    onClick = { onQ(""); engine.results = emptyList() }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Close, L.t("Clear"), tint = c.sub, modifier = Modifier.size(20.dp))
                        }
                    }

                    if (q.isEmpty()) {
                        Box(
                            Modifier
                                .padding(end = 8.dp)
                                .size(42.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(c.accent)
                                .pressClick { voice() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.Mic,
                                L.t("Voice search"),
                                tint = if (c.accent.luminance() > 0.5f) Color(0xFF003258) else Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = {
                engine.search(q)
                focusManager.clearFocus()
            }),
            shape = shape,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = c.surface, unfocusedContainerColor = c.surface, disabledContainerColor = c.surface,
                focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent, disabledIndicatorColor = Color.Transparent,
                focusedTextColor = c.text, unfocusedTextColor = c.text, disabledTextColor = c.sub,
                focusedPlaceholderColor = c.sub, unfocusedPlaceholderColor = c.sub, disabledPlaceholderColor = c.sub,
                cursorColor = c.accent,
            ),
            modifier = Modifier
                .fillMaxSize()
                .focusRequester(focus)
                .onFocusChanged { focusState ->
                    if (focusState.isFocused) {
                        onSearchActiveChange(true)
                    }
                }
        )
    }
} }

@Composable
private fun ImmSuggestions(
    engine: NavEngine,
    onQuery: (String) -> Unit,
    onPick: (Place) -> Unit
) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(24.dp)
    val recents = remember(engine.places) { engine.places.recents().take(5) }
    val here = engine.fix?.pos

    LazyColumn(
        Modifier
            .fillMaxWidth()
            .heightIn(max = 440.dp)
            .shadow(
                elevation = 8.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.16f),
                spotColor = Color.Black.copy(alpha = 0.22f)
            )
            .clip(shape)
            .background(c.panel)
            .padding(vertical = 12.dp)
    ) {
        item {
            Text(
                L.t("QUICK CATEGORIES"),
                color = c.sub,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
            Row(
                Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val chips = listOf(
                    Triple("Fuel", Icons.Rounded.LocalGasStation, Color(0xFFEA4335)),
                    Triple("EV Charging", Icons.Rounded.EvStation, Color(0xFF34A853)),
                    Triple("Food", Icons.Rounded.Restaurant, Color(0xFFFBBC04)),
                    Triple("Coffee", Icons.Rounded.LocalCafe, Color(0xFF825500)),
                    Triple("Parking", Icons.Rounded.LocalParking, Color(0xFF4285F4)),
                    Triple("Groceries", Icons.Rounded.Storefront, Color(0xFF009688))
                )
                for ((label, icon, color) in chips) {
                    Row(
                        Modifier
                            .height(38.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(color.copy(alpha = 0.12f))
                            .pressClick { onQuery(label) }
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
                        Text(
                            label,
                            color = c.text,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(start = 6.dp)
                        )
                    }
                }
            }
        }

        if (recents.isNotEmpty()) {
            item {
                Spacer(Modifier.height(8.dp))
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = c.line.copy(alpha = 0.35f),
                    thickness = 0.5.dp
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    L.t("RECENT DESTINATIONS"),
                    color = c.sub,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
            items(recents) { p ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = androidx.compose.material3.ripple(),
                            onClick = { onPick(p); engine.pickPlace(p) }
                        )
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier.size(38.dp).clip(RoundedCornerShape(14.dp)).background(c.tile),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.History, null, tint = c.sub, modifier = Modifier.size(20.dp))
                    }
                    Column(Modifier.padding(start = 14.dp).weight(1f)) {
                        Text(p.name, color = c.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(p.sub, color = c.sub, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    if (here != null) {
                        val d = Geo.fmtDist(Geo.dist(here, p.pos), engine.imperial)
                        Box(
                            Modifier.clip(RoundedCornerShape(50)).background(c.tile).padding(horizontal = 9.dp, vertical = 4.dp)
                        ) {
                            Text(d, color = c.sub, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ImmResults(engine: NavEngine, q: String, onPicked: () -> Unit) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(24.dp)
    val here = engine.fix?.pos
    val chainN = remember(engine.results, q) { if (q.trim().length >= 2) engine.chainCount(q.trim()) else 0 }
    LazyColumn(
        Modifier
            .fillMaxWidth()
            .heightIn(max = 480.dp)
            .shadow(
                elevation = 8.dp,
                shape = shape,
                clip = false,
                ambientColor = Color.Black.copy(alpha = 0.16f),
                spotColor = Color.Black.copy(alpha = 0.22f)
            )
            .clip(shape)
            .background(c.panel)
            .padding(vertical = 6.dp)
    ) {
        if (chainN >= 2) item { SeeAllRow(engine, q.trim(), chainN) { onPicked() } }
        itemsIndexed(engine.results) { idx, p ->
            if (idx > 0 || chainN >= 2) {
                HorizontalDivider(
                    modifier = Modifier.padding(start = 72.dp, end = 16.dp),
                    color = c.line.copy(alpha = 0.35f),
                    thickness = 0.5.dp
                )
            }
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = androidx.compose.material3.ripple(),
                        onClick = { onPicked(); engine.pickPlace(p) }
                    )
                    .padding(horizontal = 16.dp, vertical = 11.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ExpressivePlaceIcon(p, 42.dp)
                Column(Modifier.padding(start = 14.dp).weight(1f)) {
                    Text(p.name, color = c.text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(p.sub, color = c.sub, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                if (here != null) {
                    val d = Geo.fmtDist(Geo.dist(here, p.pos), engine.imperial)
                    Box(
                        Modifier
                            .clip(RoundedCornerShape(50))
                            .background(c.tile)
                            .padding(horizontal = 9.dp, vertical = 4.dp)
                    ) {
                        Text(d, color = c.sub, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
internal fun ImmChip(icon: ImageVector, tint: Color, label: String, onClick: () -> Unit) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(20.dp)
    Row(
        Modifier.height(46.dp).panel(6.dp, shape, c.surface).pressClick(onClick).padding(start = 8.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(30.dp).clip(CircleShape).background(tint.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) { Icon(icon, null, tint = tint, modifier = Modifier.size(18.dp)) }
        Text(label, color = c.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, softWrap = false, modifier = Modifier.padding(start = 8.dp))
    }
}

/** Under the search bar: sleek Material 3 Expressive horizontal chip carousel. */
@Composable
private fun ImmChips(engine: NavEngine, focusSearch: () -> Unit) {
    val c = LocalVw.current
    val home = engine.places.slot("home")
    val work = engine.places.slot("work")
    LaunchedEffect(Unit) { while (true) { engine.refreshSlotTimes(); delay(60_000) } }

    val homeSub = when {
        home == null -> null
        engine.slotMins["home"] != null && engine.slotMins["home"]!! > 0 -> Geo.fmtDur(engine.slotMins["home"]!! * 60.0)
        else -> null
    }
    val workSub = when {
        work == null -> null
        engine.slotMins["work"] != null && engine.slotMins["work"]!! > 0 -> Geo.fmtDur(engine.slotMins["work"]!! * 60.0)
        else -> null
    }

    val picks = chosenShortcuts(engine)

    Row(
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ExpressiveNavChip(
            icon = Icons.Rounded.Home,
            tint = Color(0xFF4C8DFF),
            label = L.t("Home") + (if (homeSub != null) " · $homeSub" else ""),
            onClick = {
                if (home != null) engine.startRoute(home)
                else { engine.pendingSave = "home"; engine.toast(L.t("Search for your home address"), 3500); focusSearch() }
            }
        )
        ExpressiveNavChip(
            icon = Icons.Rounded.Work,
            tint = Color(0xFFF29900),
            label = L.t("Work") + (if (workSub != null) " · $workSub" else ""),
            onClick = {
                if (work != null) engine.startRoute(work)
                else { engine.pendingSave = "work"; engine.toast(L.t("Search for your work address"), 3500); focusSearch() }
            }
        )
        for (s in picks) {
            ExpressiveNavChip(
                icon = s.icon,
                tint = s.color,
                label = L.t(s.desc),
                onClick = { engine.loadNearby(s.kind, false) }
            )
        }
    }
}

@Composable
private fun ExpressiveNavChip(
    icon: ImageVector,
    tint: Color,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = LocalVw.current
    // MD3 Expressive Assist Chip: 8dp corner radius, 36dp height, subtle border, direct leading icon
    val shape = RoundedCornerShape(8.dp)
    Row(
        modifier
            .height(36.dp)
            .shadow(
                elevation = 1.dp,
                shape = shape,
                clip = false,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.12f)
            )
            .clip(shape)
            .background(c.surface)
            .border(1.dp, c.line.copy(alpha = 0.65f), shape)
            .pressClick(onClick)
            .padding(start = 10.dp, end = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(icon, null, tint = tint, modifier = Modifier.size(18.dp))
        Text(
            text = label,
            color = c.text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
private fun PlaceTile(engine: NavEngine, modifier: Modifier, icon: ImageVector, tint: Color, label: String, place: com.headunit.launcher.Place?, mins: Int?, onClick: () -> Unit) {
    val c = LocalVw.current
    val here = engine.fix?.pos
    val sub = when {
        place == null -> L.t("Tap to set")
        mins == 0 -> L.t("You're here")
        mins != null && mins > 0 -> Geo.fmtDur(mins * 60.0)
        here != null -> Geo.fmtDist(Geo.dist(here, place.pos), engine.imperial)
        else -> place.sub
    }
    Row(modifier.height(58.dp).panel(5.dp, RoundedCornerShape(22.dp), c.surface).pressClick(onClick).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(tint.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) { Icon(icon, null, tint = tint, modifier = Modifier.size(20.dp)) }
        Column(Modifier.padding(start = 10.dp).weight(1f)) {
            Text(if (place == null) L.t("Set {0}", if (L.en) label.lowercase() else label) else label, color = c.text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(sub, color = c.sub, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun FindButton(icon: ImageVector, tint: Color, desc: String, onClick: () -> Unit) {
    val c = LocalVw.current
    val shape = RoundedCornerShape(16.dp)
    Box(Modifier.size(52.dp).panel(5.dp, shape, c.surface).pressClick(onClick), contentAlignment = Alignment.Center) {
        Icon(icon, desc, tint = tint, modifier = Modifier.size(24.dp))
    }
}

/** A place sent from your phone: starts by itself after 8 seconds unless you tap "Not now". */
@Composable
private fun PhoneDestCard(engine: NavEngine, p: com.headunit.launcher.Place) {
    val c = LocalVw.current
    var left by remember(p) { mutableStateOf(8) }
    LaunchedEffect(p) { while (left > 0) { delay(1000); left-- }; engine.takePhoneDest(true) }
    Row(Modifier.fillMaxWidth().panel(10.dp, RoundedCornerShape(22.dp), c.surface).padding(start = 14.dp, end = 10.dp, top = 10.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.size(38.dp).clip(CircleShape).background(c.accent.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.PhoneAndroid, null, tint = c.accent, modifier = Modifier.size(21.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(L.t("From your phone: {0}", p.name), color = c.text, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            // the whole trip came along: say how many stops, so it's clear they're coming too
            val n = engine.phoneStops.size
            Text(L.t("Starting in {0} s", left) + (if (n == 1) " · " + L.t("1 stop") else if (n > 1) " · " + L.t("{0} stops", n) else ""), color = c.sub, fontSize = 13.sp)
        }
        ImmPill(L.t("Go"), { engine.takePhoneDest(true) }, filled = true)
        ImmPill(L.t("Not now"), { engine.takePhoneDest(false) })
    }
}

/** Where you parked (saved on the phone when Android Auto disconnects): walk there, or clear it. Shown for 2 days. */
@Composable
private fun ParkedCard(engine: NavEngine) {
    val c = LocalVw.current
    val raw = engine.prefs.s(PreferenceKeys.PARKED_SPOT, "")
    val parts = raw.split(',')
    val spot = parts.getOrNull(0)?.toDoubleOrNull()?.let { la -> parts.getOrNull(1)?.toDoubleOrNull()?.let { lo -> LL(la, lo) } } ?: return
    val at = parts.getOrNull(2)?.toLongOrNull() ?: return
    val ageMin = ((System.currentTimeMillis() - at) / 60_000L).coerceAtLeast(0L)
    if (ageMin > 48 * 60) return
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val here = engine.fix?.pos
    // (not while you're still at the car)
    if (here != null && Geo.dist(here, spot) < 80.0) return
    val ago = when { ageMin < 1 -> L.t("just now"); ageMin < 60 -> L.t("{0} min ago", ageMin); ageMin < 24 * 60 -> L.t("{0} h ago", ageMin / 60); else -> "yesterday" }
    Row(Modifier.fillMaxWidth().panel(10.dp, RoundedCornerShape(22.dp), c.surface).padding(start = 14.dp, end = 8.dp, top = 10.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.size(38.dp).clip(CircleShape).background(c.accent.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.DirectionsCar, null, tint = c.accent, modifier = Modifier.size(21.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(L.t("Your car"), color = c.text, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(L.t("Parked {0}", ago) + (if (here != null) " · " + Geo.fmtDist(Geo.dist(here, spot), engine.imperial) else ""), color = c.sub, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        // walking directions in the phone's maps app (Horizon Nav plans driving routes); just the spot if there's none
        ImmPill(L.t("Walk back"), {
            val walk = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(String.format(java.util.Locale.US, "google.navigation:q=%.6f,%.6f&mode=w", spot.lat, spot.lon)))
                .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
            val geo = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(String.format(java.util.Locale.US, "geo:%.6f,%.6f?q=%.6f,%.6f(Your car)", spot.lat, spot.lon, spot.lat, spot.lon)))
                .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
            try { ctx.startActivity(walk) } catch (e: Exception) { try { ctx.startActivity(geo) } catch (x: Exception) { engine.toast(L.t("No walking maps app on this phone"), 3000) } }
        }, filled = true)
        Box(Modifier.size(40.dp).clip(CircleShape).clickable { engine.prefs.put(PreferenceKeys.PARKED_SPOT, "") }, contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.Close, L.t("Forget where you parked"), tint = c.sub, modifier = Modifier.size(22.dp))
        }
    }
}

/** Resume a trip, a suggested trip, and saved & recent places. */
@Composable
private fun ImmQuick(engine: NavEngine, @Suppress("UNUSED_PARAMETER") showSaved: Boolean = false) {
    val c = LocalVw.current
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ParkedCard(engine)
        val quickBg = androidx.compose.ui.graphics.lerp(c.surface, c.accent, if (c.dark) 0.08f else 0.04f)
        val cardShape = RoundedCornerShape(22.dp)
        val quickBorder = c.line.copy(alpha = 0.6f)

        engine.resume?.let { rp ->
            Row(
                Modifier.fillMaxWidth()
                    .shadow(6.dp, cardShape, ambientColor = Color.Black.copy(alpha = 0.12f), spotColor = Color.Black.copy(alpha = 0.18f))
                    .clip(cardShape)
                    .background(quickBg)
                    .border(1.dp, quickBorder, cardShape)
                    .clickable { engine.startRoute(rp) }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(c.accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Route, null, tint = c.accent, modifier = Modifier.size(24.dp))
                }
                Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                    Text(L.t("Resume trip to {0}", rp.name), color = c.text, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Spacer(Modifier.height(2.dp))
                    Text(L.t("You hadn't arrived when the app closed"), color = c.sub, fontSize = 12.sp)
                }
                Icon(
                    Icons.Rounded.Close,
                    L.t("Dismiss"),
                    tint = c.sub,
                    modifier = Modifier.size(24.dp).clickable { engine.resume = null; engine.prefs.put(PreferenceKeys.RESUME, "{}") }
                )
            }
        }
        // predictive destination with the live journey time (checked again every few minutes while the map is idle)
        LaunchedEffect(engine.fix != null) { while (true) { engine.refreshPrediction(); delay(60_000) } }
        val pr = engine.prediction?.takeIf { engine.prefs.b(PreferenceKeys.PREDICT, true) }
        if (pr != null) Row(
            Modifier.fillMaxWidth()
                .shadow(6.dp, cardShape, ambientColor = Color.Black.copy(alpha = 0.12f), spotColor = Color.Black.copy(alpha = 0.18f))
                .clip(cardShape)
                .background(quickBg)
                .border(1.dp, quickBorder, cardShape)
                .clickable { engine.startRoute(pr.place) }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(c.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(when (pr.title) { "Home" -> Icons.Rounded.Home; "Work" -> Icons.Rounded.Work; else -> Icons.Rounded.History }, null, tint = c.accent, modifier = Modifier.size(24.dp))
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(listOfNotNull(pr.title, if (pr.mins >= 0) Geo.fmtDur(pr.mins * 60.0) else null, pr.note.ifBlank { null }).joinToString(" · "),
                    color = c.text, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(2.dp))
                val arrive = if (pr.mins >= 0) L.t("Arrive about ") + com.headunit.launcher.Clock.hm(System.currentTimeMillis() + pr.mins * 60_000L) else pr.place.sub
                Text(if (pr.delayMin >= 3) L.t("{0} · +{1} min delays", arrive, pr.delayMin) else arrive, color = c.sub, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(c.accent)
                    .clickable { engine.startRoute(pr.place) }
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(L.t("Go"), color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
            }
        }
        // (Settings "Suggest where you're going" switches this one off too: it used to stay on regardless, GitHub #73)
        val suggestion = remember { engine.habits.suggest(System.currentTimeMillis()) }?.takeIf { engine.prefs.b(PreferenceKeys.PREDICT, true) }
        if (pr == null && suggestion != null) Row(
            Modifier.fillMaxWidth()
                .shadow(6.dp, cardShape, ambientColor = Color.Black.copy(alpha = 0.12f), spotColor = Color.Black.copy(alpha = 0.18f))
                .clip(cardShape)
                .background(quickBg)
                .border(1.dp, quickBorder, cardShape)
                .clickable { engine.startRoute(suggestion) }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(c.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.History, null, tint = c.accent, modifier = Modifier.size(24.dp))
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(L.t("Going to {0}?", suggestion.name), color = c.text, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (suggestion.sub.isNotBlank()) {
                    Spacer(Modifier.height(2.dp))
                    Text(suggestion.sub, color = c.sub, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(c.accent)
                    .clickable { engine.startRoute(suggestion) }
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(L.t("Go"), color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
            }
        }
    }
}

/**
 * Every turn still ahead, opened by tapping the turn card: the arrow, what to do and onto which road, how far away it is and
 * roughly when you'll get there. Tapping a turn shows it on the map and offers to avoid that road. It opens over the trip card,
 * closes by itself 5 seconds after the last touch, and the map goes back to following you.
 */
@Composable
private fun ItineraryCard(engine: NavEngine) {
    @Suppress("UNUSED_VARIABLE") val tick = engine.turn   // read so the list moves along as you drive
    val rows = engine.itinerary()
    val shape = RoundedCornerShape(24.dp)
    val c = LocalVw.current
    val turnBg = if (c.dark) Color(0xFF0C563B) else Color(0xFF0E6E4D)
    var picked by remember { mutableStateOf(-1) }
    var touched by remember { mutableStateOf(0) }
    val listState = androidx.compose.foundation.lazy.rememberLazyListState()
    // folds away 5 seconds after the last touch (scrolling the list counts)
    LaunchedEffect(listState.isScrollInProgress) { if (listState.isScrollInProgress) touched++ }
    LaunchedEffect(touched, listState.isScrollInProgress) { if (!listState.isScrollInProgress) { delay(5_000); engine.closeItinerary() } }
    LaunchedEffect(rows.isEmpty()) { if (rows.isEmpty()) engine.closeItinerary() }
    Column(
        Modifier.fillMaxWidth()
            .shadow(6.dp, shape, ambientColor = Color.Black.copy(alpha = 0.18f), spotColor = Color.Black.copy(alpha = 0.28f))
            .clip(shape)
            .background(turnBg)
            .border(1.dp, Color.White.copy(alpha = 0.16f), shape)
    ) {
        Row(Modifier.fillMaxWidth().padding(start = 18.dp, end = 12.dp, top = 12.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(L.t("Your route"), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                val e = engine.eta
                Text("${rows.size} ${if (rows.size == 1) "step" else "steps"}" + (if (e != null) " · " + Geo.fmtDist(e.dist, engine.imperial) + L.t(" · arrive ") + e.arrive else ""),
                    color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
            }
            Box(
                Modifier.size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.Black.copy(alpha = 0.22f))
                    .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(14.dp))
                    .clickable { engine.closeItinerary() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Close, L.t("Close"), tint = Color.White, modifier = Modifier.size(22.dp))
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = 0.12f)))
        LazyColumn(Modifier.fillMaxWidth().heightIn(max = 420.dp).background(Color.Black.copy(alpha = 0.20f)), state = listState) {
            items(rows, key = { it.index }) { row ->
                val sel = picked == row.index
                Column(Modifier.fillMaxWidth().background(if (sel) Color.White.copy(alpha = 0.10f) else Color.Transparent)
                    .clickable { touched++; picked = row.index; engine.previewTurn(row) }.padding(horizontal = 16.dp, vertical = 10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ManeuverArrow(row.maneuver, Geo.maneuverAngle(row.maneuver), Modifier.size(30.dp), roundaboutExit = row.exit, roundaboutClockwise = !engine.mirrored)
                        Column(Modifier.padding(start = 14.dp).weight(1f)) {
                            Text(row.text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text(listOfNotNull(row.tag.ifBlank { null }, "about " + row.arrive).joinToString(" · "), color = Color.White.copy(alpha = 0.75f), fontSize = 12.sp, maxLines = 1)
                        }
                        Text(Geo.fmtDist(row.dist, engine.imperial), color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 10.dp))
                    }
                    if (sel && row.road.isNotBlank()) Row(Modifier.padding(start = 44.dp, top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(L.t("Avoid {0}", row.road), color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clip(RoundedCornerShape(50)).background(Color.White.copy(alpha = 0.18f)).clickable { engine.avoidTurnRoad(row) }.padding(horizontal = 14.dp, vertical = 7.dp))
                    }
                }
            }
        }
    }
}

/** Docked MD3 Expressive sheet for comparing your active route with live alternatives. */
@Composable
private fun RoutesBox(engine: NavEngine, narrow: Boolean = false, alignEnd: Boolean = false, centred: Boolean = false) { TextSides {
    val c = LocalVw.current
    val eta = engine.eta
    val alts = engine.liveAlts
    val shape = RoundedCornerShape(26.dp)
    val sheetBg = if (c.dark) MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.96f) else MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.97f)
    val onAccent = if (c.accent.luminance() > 0.5f) Color(0xFF003258) else Color.White
    val subtitle = when {
        engine.altSearching -> L.t("Looking for other routes…")
        alts.isNotEmpty() -> L.t("Tap a route to switch to it, or tap it on the map")
        else -> L.t("No other routes right now")
    }
    Column(
        Modifier
            .padding(
                start = if (narrow) 16.dp else if (alignEnd || centred) 0.dp else 16.dp,
                end = if (narrow) 16.dp else if (!alignEnd || centred) 0.dp else 16.dp,
                bottom = 16.dp
            )
            .then(if (narrow) Modifier.fillMaxWidth() else Modifier.width(400.dp))
            .shadow(8.dp, shape, ambientColor = Color.Black.copy(alpha = 0.14f), spotColor = Color.Black.copy(alpha = 0.22f))
            .clip(shape)
            .background(sheetBg)
            .border(1.dp, c.line.copy(alpha = 0.6f), shape)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        if (narrow) {
            Box(
                Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 10.dp)
                    .width(36.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(c.line.copy(alpha = 0.65f))
            )
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(c.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.AltRoute, null, tint = c.accent, modifier = Modifier.size(20.dp))
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(L.t("Other routes"), color = c.text, fontSize = 18.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(subtitle, color = c.sub, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            if (engine.altSearching) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(end = 10.dp).size(18.dp),
                    color = c.accent,
                    strokeWidth = 2.dp
                )
            }
            Box(
                Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(c.tile)
                    .border(1.dp, c.line.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                    .pressClick { engine.closeAlternatives() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Close, L.t("Close"), tint = c.text, modifier = Modifier.size(20.dp))
            }
        }
        Column(
            Modifier
                .padding(top = 12.dp)
                .heightIn(max = 260.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (eta != null) {
                val activeShape = RoundedCornerShape(18.dp)
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clip(activeShape)
                        .background(c.accent.copy(alpha = if (c.dark) 0.18f else 0.12f))
                        .border(2.dp, c.accent, activeShape)
                        .pressClick { engine.closeAlternatives() }
                        .padding(horizontal = 14.dp, vertical = 12.dp)
                ) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            Geo.fmtDur(eta.secs),
                            color = if (eta.delayMin >= 10) Bad else c.text,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1
                        )
                        Spacer(Modifier.weight(1f))
                        Row(
                            Modifier
                                .clip(RoundedCornerShape(50))
                                .background(c.accent)
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Check, null, tint = onAccent, modifier = Modifier.size(14.dp))
                            Text(L.t("Your route"), color = onAccent, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                        }
                    }
                    Text(
                        L.t("Arrive {0} · {1}", eta.arrive, Geo.fmtDist(eta.dist, engine.imperial)) +
                            (if (eta.delayMin >= 2) L.t(" · {0} min in traffic", eta.delayMin) else ""),
                        color = c.sub,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            for ((i, a) in alts.withIndex()) {
                val secs = (eta?.secs ?: 0.0) + a.diffMin * 60.0
                val arrive = com.headunit.launcher.Clock.hm(System.currentTimeMillis() + (secs * 1000).toLong())
                val split = a.route.cum.getOrNull(a.divIdx) ?: 0.0
                val toSplit = (eta?.dist ?: 0.0) - ((engine.route?.len ?: 0.0) - a.divergeOff)
                val dist = (toSplit.coerceAtLeast(0.0) + (a.route.len - split)).coerceAtLeast(0.0)
                val via = a.route.steps.firstOrNull { it.off > split && it.street.isNotBlank() }?.street
                val diff = when { a.diffMin < 0 -> L.t("{0} min faster", -a.diffMin); a.diffMin > 0 -> L.t("{0} min slower", a.diffMin); else -> L.t("Same time") }
                val traffic = when (a.traffic) { -1 -> L.t("Less traffic"); 1 -> L.t("More traffic"); else -> L.t("Similar traffic") }
                val badgeBg = when {
                    a.diffMin < 0 -> if (c.dark) Color(0xFF143D29) else Color(0xFFD8F5E3)
                    a.diffMin > 0 -> if (c.dark) Color(0xFF422C08) else Color(0xFFFFECC7)
                    else -> c.surface
                }
                val badgeFg = when {
                    a.diffMin < 0 -> if (c.dark) Color(0xFF6EE7A0) else Color(0xFF0F6B3A)
                    a.diffMin > 0 -> if (c.dark) Color(0xFFFFCB6B) else Color(0xFF8A4F00)
                    else -> c.sub
                }
                val trafficDotCol = when {
                    a.traffic < 0 -> if (c.dark) Color(0xFF5BE38F) else Color(0xFF188038)
                    a.traffic > 0 -> if (c.dark) Color(0xFFFF6B5E) else Color(0xFFD93025)
                    else -> if (c.dark) Color(0xFFFFC94D) else Color(0xFFD68400)
                }
                val rowShape = RoundedCornerShape(18.dp)
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(rowShape)
                        .background(c.tile.copy(alpha = if (c.dark) 0.78f else 0.72f))
                        .border(1.dp, c.line.copy(alpha = 0.6f), rowShape)
                        .pressClick { engine.switchToAlt(i) }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(Geo.fmtDur(secs), color = c.text, fontSize = 21.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                            Box(
                                Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(badgeBg)
                                    .padding(horizontal = 10.dp, vertical = 3.dp)
                            ) {
                                Text(diff, color = badgeFg, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                            }
                        }
                        Text(
                            L.t("Arrive {0} · {1}", arrive, Geo.fmtDist(dist, engine.imperial)),
                            color = c.text.copy(alpha = 0.86f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Row(Modifier.padding(top = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (via != null) {
                                Text(
                                    L.t("Via {0} · ", via),
                                    color = c.sub,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                            }
                            Box(Modifier.size(7.dp).clip(CircleShape).background(trafficDotCol))
                            Text(traffic, color = c.sub, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, modifier = Modifier.padding(start = 5.dp))
                        }
                    }
                    Box(
                        Modifier
                            .padding(start = 10.dp)
                            .size(34.dp)
                            .clip(RoundedCornerShape(11.dp))
                            .background(c.surface)
                            .border(1.dp, c.line.copy(alpha = 0.45f), RoundedCornerShape(11.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = c.accent, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
} }


/** Arabic, Hebrew and Urdu: the inside of a card reads right to left (arrow on the right, text right-aligned). */
@Composable
internal fun TextSides(content: @Composable () -> Unit) {
    if (!L.rtl) { content(); return }
    CompositionLocalProvider(androidx.compose.ui.platform.LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Rtl) { content() }
}

/** The map screen's own layout: where the cards and buttons sit follows the driving side setting, not the language. */
@Composable
internal fun FixedSides(content: @Composable () -> Unit) {
    if (!L.rtl) { content(); return }
    CompositionLocalProvider(androidx.compose.ui.platform.LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Ltr) { content() }
}
