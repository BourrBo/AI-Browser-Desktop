// FUN_14005297d @ 14005297d

void FUN_14005297d(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 8) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffff7;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x360));
  }
  return;
}

