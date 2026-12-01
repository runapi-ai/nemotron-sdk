package nemotron

import (
	"context"

	"github.com/runapi-ai/core-sdk/go/base"
	"github.com/runapi-ai/core-sdk/go/core"
	"github.com/runapi-ai/core-sdk/go/option"
)

const speechToTextPath = "/api/v1/nemotron/speech_to_text"

type Client struct {
	base.Base
	SpeechToText *SpeechToText
}

func NewClient(opts ...option.ClientOption) (*Client, error) {
	resolved, err := option.ResolveClientOptions(opts...)
	if err != nil {
		return nil, err
	}
	http, err := core.NewHTTPClient(resolved)
	if err != nil {
		return nil, err
	}
	return NewClientWithHTTP(http), nil
}

func NewClientWithHTTP(http core.HTTPClient) *Client {
	return &Client{Base: base.New(http), SpeechToText: &SpeechToText{http: http}}
}

type SpeechToText struct{ http core.HTTPClient }

func (r *SpeechToText) Create(ctx context.Context, params SpeechToTextParams, opts ...option.RequestOption) (*core.TaskCreateResponse, error) {
	requestOptions, _ := option.ResolveRequestOptions(opts...)
	return core.PostJSON[core.TaskCreateResponse](ctx, r.http, speechToTextPath, core.CompactParams(params), requestOptions)
}

// Get fetches the current status of a Nemotron speech-to-text task by id.
func (r *SpeechToText) Get(ctx context.Context, id string, opts ...option.RequestOption) (*SpeechToTextResponse, error) {
	requestOptions, _ := option.ResolveRequestOptions(opts...)
	return core.GetJSON[SpeechToTextResponse](ctx, r.http, core.ResourcePath(speechToTextPath, id), requestOptions)
}

// Run submits a Nemotron speech-to-text task and polls until it completes.
func (r *SpeechToText) Run(ctx context.Context, params SpeechToTextParams, opts ...option.RequestOption) (*SpeechToTextResponse, error) {
	_, pollingOptions := option.ResolveRequestOptions(opts...)
	return core.RunAsync(ctx, func(ctx context.Context) (*core.TaskCreateResponse, error) { return r.Create(ctx, params, opts...) }, func(ctx context.Context, id string) (*SpeechToTextResponse, error) { return r.Get(ctx, id, opts...) }, pollingOptions)
}
