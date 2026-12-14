// FUN_140053574 @ 140053574

void FUN_140053574(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0x20) & 4) != 0) {
    *(uint *)(param_2 + 0x20) = *(uint *)(param_2 + 0x20) & 0xfffffffb;
    FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x138));
  }
  return;
}

