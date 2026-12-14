// _set_fmode @ 14003d8fc

/* Library Function - Single Match
    _set_fmode
   
   Library: Visual Studio 2012 Release */

errno_t __cdecl _set_fmode(int _Mode)

{
  errno_t eVar1;
  ulong *puVar2;
  
  if (((_Mode - 0x4000U & 0xffff3fff) == 0) && (_Mode != 0xc000)) {
    LOCK();
    UNLOCK();
    eVar1 = 0;
    DAT_1400746f8 = _Mode;
  }
  else {
    puVar2 = __doserrno();
    *puVar2 = 0x16;
    FUN_14002d030();
    eVar1 = 0x16;
  }
  return eVar1;
}

