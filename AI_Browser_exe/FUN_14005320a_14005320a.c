// FUN_14005320a @ 14005320a

void FUN_14005320a(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x30) & 0x10) != 0) {
    *(uint *)(param_2 + 0x30) = *(uint *)(param_2 + 0x30) & 0xffffffef;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x270));
  }
  return;
}

