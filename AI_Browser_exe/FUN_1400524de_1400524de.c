// FUN_1400524de @ 1400524de

void FUN_1400524de(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 4) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffb;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x48));
  }
  return;
}

