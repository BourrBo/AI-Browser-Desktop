// FUN_1400525ff @ 1400525ff

void FUN_1400525ff(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x90) & 1) != 0) {
    *(uint *)(param_2 + 0x90) = *(uint *)(param_2 + 0x90) & 0xfffffffe;
    FUN_1400039d0((ios_base *)(*(longlong *)(param_2 + 0x80) + 0xb0));
  }
  return;
}

