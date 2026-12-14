// FUN_1400542fb @ 1400542fb

void FUN_1400542fb(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x48) & 1) != 0) {
    *(uint *)(param_2 + 0x48) = *(uint *)(param_2 + 0x48) & 0xfffffffe;
    FUN_1400039d0((ios_base *)(*(longlong *)(param_2 + 0x30) + 0x10));
  }
  return;
}

