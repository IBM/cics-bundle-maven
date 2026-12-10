/*-
 * #%L
 * CICS Bundle Maven Plugin
 * %%
 * Copyright (C) 2019 IBM Corp.
 * %%
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 * 
 * SPDX-License-Identifier: EPL-2.0
 * #L%
 */
import com.ibm.cics.cbmp.DeployPreBuild

context.get("wireMockServer").shutdownServer()

File buildLog = new File(basedir, 'build.log')

assert buildLog.exists()
// Deployment with <insecure> set
assert buildLog.text.contains("[INFO] Deploying test-app-bundle-0.0.1-SNAPSHOT.zip to https://localhost:${wiremockPort} into region cicsplex/region")
assert buildLog.text.contains("[INFO] Bundle deployed")

// Deployment without <insecure> set
assert buildLog.text.contains("[ERROR] Failed to execute goal com.ibm.cics:cics-bundle-maven-plugin:")
assert buildLog.text.contains("deploy (deploy-and-fail-because-self-signed) on project test-bundle-deploy-insecure")
assert buildLog.text.contains("PKIX path building failed")
assert buildLog.text.contains("Caused by: org.apache.maven.plugin.MojoExecutionException:")
