// FUN_14001a524 @ 14001a524

void FUN_14001a524(void)

{
  code *pcVar1;
  
  FUN_140024e64(0x140056cd8);
  pcVar1 = (code *)swi(3);
  (*pcVar1)();
  return;
}

