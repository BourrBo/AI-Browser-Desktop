// FUN_1400524b8 @ 1400524b8

void FUN_1400524b8(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 1) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffe;
    thunk_FUN_140004ccc(*(longlong **)(param_2 + 0x40));
  }
  return;
}

