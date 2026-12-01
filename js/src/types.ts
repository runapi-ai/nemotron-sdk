import { modelValues } from './contract_gen';
export const NemotronModels = modelValues.speechToText;
export type NemotronSpeechToTextModel = typeof NemotronModels[keyof typeof NemotronModels];
import type { AsyncTaskStatus, TaskResponse } from '@runapi.ai/core';
export interface TaskCreateResponse {
  id: string;
  status?: AsyncTaskStatus;
}

export interface SpeechToTextParams {
  source_audio_url: string;
  model: NemotronSpeechToTextModel;
  /** Include word timestamps. Defaults to false. */
  timestamps?: boolean;
  /** Target language code. Omit when timestamps is true. */
  target_language?: string;
  callback_url?: string;
}

export interface SpeechToTextResponse extends TaskResponse {
  text?: string;
  duration?: number;
  url?: string;
  expires_at?: string;
}

export type CompletedSpeechToTextResponse = SpeechToTextResponse & {
  status: 'completed';
  text: string;
  duration: number;
  url: string;
  expires_at: string;
};
