import { describe, expect, it, vi } from 'vitest';
import type { HttpClient } from '@runapi.ai/core';
import { SpeechToText } from '../../src/resources/speech-to-text';

describe('Nemotron transcription', () => {
  it('creates a task with false timestamps and decodes its result', async () => {
    const http: HttpClient = { request: vi.fn() };
    vi.mocked(http.request).mockResolvedValueOnce({ id: 'task_1', status: 'processing' });
    const resource = new SpeechToText(http);

    const task = await resource.create({
      model: 'nemotron-3.5-transcribe',
      source_audio_url: 'https://cdn.runapi.ai/public/samples/voice.mp3',
      timestamps: false,
      target_language: 'en',
    });

    expect(task).toEqual({ id: 'task_1', status: 'processing' });
    expect(http.request).toHaveBeenCalledWith('POST', '/api/v1/nemotron/speech_to_text', {
      body: {
        model: 'nemotron-3.5-transcribe',
        source_audio_url: 'https://cdn.runapi.ai/public/samples/voice.mp3',
        timestamps: false,
        target_language: 'en',
      },
    });

    const result = {
      id: 'task_1',
      status: 'completed',
      text: 'Hello',
      duration: 12.64,
      url: 'https://file.runapi.ai/transcript.json',
      expires_at: '2026-12-01T00:00:00Z',
    };
    vi.mocked(http.request).mockResolvedValueOnce(result);

    expect(await resource.get('task_1')).toEqual(result);
    expect(http.request).toHaveBeenLastCalledWith('GET', '/api/v1/nemotron/speech_to_text/task_1', {});
  });
});
