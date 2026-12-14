// FUN_140053c83 @ 140053c83

void FUN_140053c83(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x44) & 1) != 0) {
    *(uint *)(param_2 + 0x44) = *(uint *)(param_2 + 0x44) & 0xfffffffe;
    FUN_140003d70(param_2 + 0x50);
  }
  return;
}

