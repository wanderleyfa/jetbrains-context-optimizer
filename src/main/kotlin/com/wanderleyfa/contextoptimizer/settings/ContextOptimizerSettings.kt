package com.wanderleyfa.contextoptimizer.settings

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.service

@Service(Service.Level.APP)
@State(name = "ContextOptimizerSettings", storages = [Storage("contextOptimizer.xml")])
class ContextOptimizerSettings : PersistentStateComponent<ContextOptimizerSettings.State> {

    data class State(var lineThreshold: Int = 80)

    private var myState = State()

    override fun getState(): State = myState
    override fun loadState(state: State) { myState = state }

    var lineThreshold: Int
        get() = myState.lineThreshold
        set(value) { myState.lineThreshold = value.coerceIn(10, 500) }

    companion object {
        val instance: ContextOptimizerSettings get() = service()
    }
}
