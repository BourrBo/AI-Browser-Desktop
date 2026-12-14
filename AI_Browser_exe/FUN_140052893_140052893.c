// FUN_140052893 @ 140052893

void FUN_140052893(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 1) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffe;
    FUN_140003c60(*(longlong **)(param_2 + 0x58));
  }
  return;
}

