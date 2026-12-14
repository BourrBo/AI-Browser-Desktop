// FUN_140052655 @ 140052655

void FUN_140052655(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x50) & 1) != 0) {
    *(uint *)(param_2 + 0x50) = *(uint *)(param_2 + 0x50) & 0xfffffffe;
    FUN_1400039d0((ios_base *)(*(longlong *)(param_2 + 0x40) + 0x90));
  }
  return;
}

