
import { useState } from 'react'
import './App.css'

interface MessageResponse {
  message: string
}

function App() {
  const [draft, setDraft] = useState<string>('')
  const [savedMessage, setSavedMessage] = useState<string>('')
  const [loading, setLoading] = useState<boolean>(false)
  const [error, setError] = useState<string>('')
  const [notice, setNotice] = useState<string>('')

  async function fetchMessage(): Promise<void> {
    setLoading(true)
    setError('')
    setNotice('')

    try {
      const response = await fetch('/api/hello')

      if (response.status == 404) {
        setSavedMessage('')
        setNotice('No message has been saved yet')
        return
      }

      if (!response.ok) {
        throw new Error(`HTTP error: ${response.status}`)
      }

      const data: MessageResponse = await response.json()

      setSavedMessage(data.message)
      setNotice('Message retrieved successfully.')
    } catch (err: unknown) {
      setError(
        err instanceof Error
          ? err.message
          : 'An unexpected error occurred',
      )
    } finally {
      setLoading(false)
    }
  }

  async function saveMessage(): Promise<void> {
    setLoading(true)
    setError('')
    setNotice('')

    try {
      const response = await fetch('api/hello', {
        method: 'PUT',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({message: draft}),
      })

      if(!response.ok) {
        throw new Error(`HTTP error: ${response.status}`)
      }

      const data: MessageResponse = await response.json()

      setSavedMessage(data.message)
      setDraft(data.message)
      setNotice('Message saved successfully.')
    } catch (err: unknown) {
      setError(
        err instanceof Error
          ? err.message
          : 'An unexpected error occurred',
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <main className="app">
      <h1>My Thesis PWA</h1>
      <p>My first React-to-Spring Boot connection.</p>

      <form
        onSubmit={(event) => {
          event.preventDefault()
          void saveMessage()
        }}
      >
        <label htmlFor="message-input">Message to save</label>

        <input
          id="message-input"
          type="text"
          value={draft}
          onChange={(event) => setDraft(event.target.value)}
          placeholder="Enter a message..."
          disabled={loading}
        />

        <button
          type="submit"
          disabled={loading || !draft.trim()}
        >
          {loading ? 'Working...' : 'Save message'}
        </button>
      </form>

      <button
        type="button"
        onClick={() => void fetchMessage()}
        disabled={loading}
      >
        {loading ? 'Working...' : 'Get message'}
      </button>

      <section aria-live="polite">
        <h2>Stored message</h2>

        {savedMessage ? (
          <p>{savedMessage}</p>
        ) : (
          <p>No message loaded.</p>
        )}
      </section>

      {notice && <p role="status">{notice}</p>}
      {error && <p role="alert">Request failed: {error}</p>}
    </main>
  )
}

export default App
