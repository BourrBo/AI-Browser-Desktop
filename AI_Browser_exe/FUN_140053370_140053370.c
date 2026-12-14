// FUN_140053370 @ 140053370

void FUN_140053370(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 8) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffff7;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x138));
  }
  return;
}

