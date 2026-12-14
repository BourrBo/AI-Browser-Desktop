// FUN_1400535f6 @ 1400535f6

void FUN_1400535f6(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 8) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffff7;
    FID_conflict__Tidy_deallocate(*(longlong **)(param_2 + 0x28));
  }
  return;
}

