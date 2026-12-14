// FUN_140052127 @ 140052127

void FUN_140052127(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x38) & 1) != 0) {
    *(uint *)(param_2 + 0x38) = *(uint *)(param_2 + 0x38) & 0xfffffffe;
    FUN_1400039d0((ios_base *)(*(longlong *)(param_2 + 0x30) + 0x88));
  }
  return;
}

