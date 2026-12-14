// FUN_140053b57 @ 140053b57

void FUN_140053b57(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 8) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xfffffff7;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x88));
  }
  return;
}

