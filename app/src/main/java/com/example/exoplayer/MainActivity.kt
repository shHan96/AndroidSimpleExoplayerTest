package com.example.exoplayer

import android.net.Uri
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TvVideoPlayer()
        }
    }
}

@Composable
fun TvVideoPlayer() {
    val context = LocalContext.current

    // 1. ExoPlayer 객체 생성
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val uri = Uri.parse("android.resource://${context.packageName}/raw/sample")
            val mediaItem = MediaItem.fromUri(uri)
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = true
        }
    }

    // 2. 화면 연결 및 포커스 처리 추가
    AndroidView(
        factory = { ctx ->
            PlayerView(ctx).apply {
                player = exoPlayer

                // [중요 1] PlayerView 자체가 포커스를 받을 수 있도록 설정
                isFocusable = true
                isFocusableInTouchMode = true

                // [중요 2] 컨트롤러가 숨겨지거나 보여질 때 동작 정의
                setControllerVisibilityListener(object : PlayerView.ControllerVisibilityListener {
                    override fun onVisibilityChanged(visibility: Int) {
                        // 컨트롤러가 사라지면(GONE), PlayerView 본체에 포커스를 줍니다.
                        // 그래야 리모컨 키를 눌렀을 때 PlayerView가 반응하여 컨트롤러를 다시 띄웁니다.
                        if (visibility == View.GONE) {
                            requestFocus()
                        }
                    }
                })

                // [중요 3] 초기 포커스 요청
                requestFocus()
            }
        },
        // [중요 4] 키 이벤트 처리 (리모컨 중앙키/엔터키 처리)
        // Compose의 AndroidView가 키 이벤트를 먹어버리는 경우를 대비해
        // 특정 키 입력 시 컨트롤러를 보이게 하거나 재생/일시정지 토글
        update = { playerView ->
            playerView.setOnKeyListener { v, keyCode, event ->
                if (event.action == KeyEvent.ACTION_DOWN) {
                    if (!playerView.isControllerFullyVisible) {
                        // 컨트롤러가 안 보일 때 아무 키나 누르면 컨트롤러 보이기
                        playerView.showController()
                        return@setOnKeyListener true
                    }
                    // D-Pad 중앙(Enter/Center) 키 처리
                    if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER || keyCode == KeyEvent.KEYCODE_ENTER) {
                        if (exoPlayer.isPlaying) {
                            exoPlayer.pause()
                        } else {
                            exoPlayer.play()
                        }
                        playerView.showController()
                        return@setOnKeyListener true
                    }
                }
                return@setOnKeyListener false
            }
        },
        modifier = Modifier.fillMaxSize()
    )

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }
}