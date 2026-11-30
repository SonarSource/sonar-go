module github.com/SonarSource/slang/sonar-go-to-slang

go 1.27.3

require (
	github.com/stretchr/testify v1.12.1
	golang.org/x/tools v0.49.0
	google.golang.org/protobuf v1.36.12
)

require go.yaml.in/yaml/v3 v3.0.5 // indirect

// golang.org/x/net appears in the module graph only because golang.org/x/crypto requires it in its own go.mod.
// No package of it is compiled into the binary ("go mod why -m golang.org/x/net" reports that it is not needed),
// so this exclude only removes it from "go mod graph" and does not change the built binary.
// "exclude" matches one exact version: after updating golang.org/x/crypto, put here the golang.org/x/net version
// that "go mod graph" reports, then run "go mod tidy".
// Test_go_mod_graph_does_not_list_golang_org_x_net in dependencies_test.go fails until this is done.
exclude golang.org/x/net v0.58.0
