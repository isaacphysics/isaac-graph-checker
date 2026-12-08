/**
 * Copyright 2019 University of Cambridge
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.isaacphysics.graphchecker.features.internals;

import org.isaacphysics.graphchecker.settings.SettingsInterface;

/**
 * A feature which matches against some kind of input or generates feature specifications based on some input.
 *
 * Note: the {@code test} methods deliberately live on the concrete instance classes ({@link InputFeature.Instance}
 * and {@link LineFeature.Instance}) where the input type is a concrete class, not here where it would be the type
 * variable {@code InputType}. Declaring them here made whether a subclass's {@code test(Line)} overrode
 * {@code test(InputType)} depend on how javac erased these inner classes, which varied with source-file order.
 *
 * @param <FeatureInstance> The class representing instances of this feature.
 * @param <InputType> The type of input this feature processes.
 * @param <GeneratedType> The type of output this feature can generate. Should be some kind of String collection.
 * @param <SettingsType> The settings type used for this feature.
 */
abstract class Feature<FeatureInstance, InputType, GeneratedType, SettingsType extends SettingsInterface>
    extends Item<FeatureInstance, InputType, GeneratedType, SettingsType> {

    /**
     * Constructor to wire up settings.
     * @param settings Settings for this feature.
     */
    Feature(SettingsType settings) {
        super(settings);
    }

    /**
     * An instance of a feature.
     */
    abstract class AbstractInstance extends Item<FeatureInstance, InputType, GeneratedType, SettingsType>.AbstractInstance {
        /**
         * Create an instance of a feature.
         * @param featureData The specification for this feature.
         * @param lineAware True if this feature is aware of which lines it is being applied to.
         */
        AbstractInstance(String featureData, boolean lineAware) {
            super(featureData, lineAware);
        }
    }
}
