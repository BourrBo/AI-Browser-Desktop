// FUN_14005361c @ 14005361c

void FUN_14005361c(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x40) & 1) != 0) {
    *(uint *)(param_2 + 0x40) = *(uint *)(param_2 + 0x40) & 0xfffffffe;
    FID_conflict__Tidy_deallocate(*(longlong **)(param_2 + 0x70));
  }
  return;
}

