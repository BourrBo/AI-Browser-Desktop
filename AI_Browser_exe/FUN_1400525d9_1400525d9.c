// FUN_1400525d9 @ 1400525d9

void FUN_1400525d9(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 4) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffb;
    FID_conflict__Tidy_deallocate(*(longlong **)(param_2 + 0x28));
  }
  return;
}

