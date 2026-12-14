// FUN_140053dcf @ 140053dcf

void FUN_140053dcf(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x34) & 1) != 0) {
    *(uint *)(param_2 + 0x34) = *(uint *)(param_2 + 0x34) & 0xfffffffe;
    thunk_FUN_140004ccc(*(longlong **)(param_2 + 0x38));
  }
  return;
}

