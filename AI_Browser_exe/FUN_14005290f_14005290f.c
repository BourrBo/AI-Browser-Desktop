// FUN_14005290f @ 14005290f

void FUN_14005290f(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 1) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffffe;
    FUN_140003c60(*(longlong **)(param_2 + 0x78));
  }
  return;
}

